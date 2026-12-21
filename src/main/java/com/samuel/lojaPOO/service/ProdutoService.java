package com.samuel.lojaPOO.service;

import com.samuel.lojaPOO.dtos.requests.inputs.produto.ProdutoInput;
import com.samuel.lojaPOO.dtos.responses.exceptions.RecursoNaoEncontradoException;
import com.samuel.lojaPOO.dtos.responses.successresponses.produto.ProdutoResponse;
import com.samuel.lojaPOO.mappers.produto.ProdutoMapper;
import com.samuel.lojaPOO.model.categoria.Categoria;
import com.samuel.lojaPOO.model.produto.Produto;
import com.samuel.lojaPOO.repository.ProdutoRepository;
import com.samuel.lojaPOO.service.categoria.CategoriaService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class ProdutoService {

    private final ProdutoRepository produtoRepository;
    private final CategoriaService categoriaService;
    private final ProdutoMapper produtoMapper;

    ProdutoService(ProdutoRepository produtoRepository, CategoriaService categoriaService, ProdutoMapper produtoMapper) {
        this.produtoRepository = produtoRepository;
        this.categoriaService = categoriaService;
        this.produtoMapper = produtoMapper;
    }

    public Produto buscarProdutoPorID(UUID id) {
        return produtoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("PRODUTO NÃO ENCONTRADO"));
    }

    public List<Produto> bucarProdutos() {
        List<Produto> produtos = produtoRepository.findAll();

        if (produtos.isEmpty()) {
            throw new RecursoNaoEncontradoException("NENHUM PRODUTO CADASTRADO");
        }

        return produtos;
    }

    public ProdutoResponse adicionarProduto(ProdutoInput input) {
        Categoria categoria = categoriaService.buscarEntidadeCategoriaPorID(input.idCategoria());

        Produto produtoMapped = produtoMapper.mapToProduto(input, categoria);
        Produto produtoSalvo = produtoRepository.save(produtoMapped);

        return new ProdutoResponse(
                produtoSalvo.getId(), produtoSalvo.getCodigo(),
                produtoSalvo.getNome(), produtoSalvo.getValorUnitario(), produtoSalvo.getCategoria()
        );
    }

    public ProdutoResponse atualizarProduto(UUID id, ProdutoInput input) {
        Produto produto = produtoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("PRODUTO NÃO ENCONTRADO"));

        produto.setNome(input.nome());
        produto.setValorUnitario(input.valorUnitario());
        produto.setCodigo(input.codigo());
        produto.setQuantidadeEstoque(input.quantidadeEstoque());
        produto.setDescricao(input.descricao());

        Produto produtoSalvo = produtoRepository.save(produto);

        return new ProdutoResponse(
                produto.getId(),
                produto.getCodigo(),
                produto.getNome(),
                produto.getValorUnitario(),
                produto.getCategoria()
        );
    }

    public void excluirProduto(UUID id) {
        buscarProdutoPorID(id);
        produtoRepository.deleteById(id);
    }

    public List<ProdutoResponse> filtrarProdutosPorCategoria(String nomeCategoria) {
        var produtos = produtoRepository.findAll();

        var produtosFiltrados = produtos
                .stream()
                .filter(p ->
                        p.getCategoria().getNome().equalsIgnoreCase(nomeCategoria)
                )
                .map(produtoMapper::mapToProdutoResponse)
                .toList();

        if (produtosFiltrados.isEmpty())
            throw new RecursoNaoEncontradoException("PRODUTOS DESSA CATEGORIA NÃO ECONTRADOS");

        return produtosFiltrados;
    }
}

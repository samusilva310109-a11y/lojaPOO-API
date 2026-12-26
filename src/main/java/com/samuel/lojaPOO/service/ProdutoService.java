package com.samuel.lojaPOO.service;

import com.samuel.lojaPOO.dtos.requests.inputs.produto.ProdutoInput;
import com.samuel.lojaPOO.dtos.responses.exceptions.RecursoNaoEncontradoException;
import com.samuel.lojaPOO.dtos.responses.successresponses.produto.ProdutoResponse;
import com.samuel.lojaPOO.mappers.produto.ProdutoMapper;
import com.samuel.lojaPOO.model.produto.Produto;
import com.samuel.lojaPOO.repository.ProdutoRepository;
import com.samuel.lojaPOO.service.categoria.CategoriaService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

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

    public ProdutoResponse buscarProdutoPorID(UUID id) {
        var produtos = produtoRepository
                .findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("PRODUTO NÃO ENCONTRADO"));

        return produtoMapper.mapToProdutoResponse(produtos);
    }

    public List<ProdutoResponse> bucarProdutos() {
        var produtos = produtoRepository.findAll()
                .stream()
                .map(produtoMapper::mapToProdutoResponse)
                .toList();

        if (produtos.isEmpty()) {
            throw new RecursoNaoEncontradoException("NENHUM PRODUTO CADASTRADO");
        }

        return produtos;
    }

    public ProdutoResponse adicionarProduto(ProdutoInput input) {
        var categoria = categoriaService.buscarEntidadeCategoriaPorID(input.idCategoria());

        var produtoMapped = produtoMapper.mapToProduto(input, categoria);
        var produtoSalvo = produtoRepository.save(produtoMapped);

        return new ProdutoResponse(
                produtoSalvo.getId(), produtoSalvo.getCodigo(),
                produtoSalvo.getNome(), produtoSalvo.getValorUnitario(), produtoSalvo.getCategoria()
        );
    }

    @Transactional
    public ProdutoResponse atualizarProduto(UUID id, ProdutoInput input) {
        Produto produto = produtoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("PRODUTO NÃO ENCONTRADO"));

        var categoria = categoriaService
                .buscarEntidadeCategoriaPorID(input.idCategoria());

        produto.setNome(input.nome());
        produto.setValorUnitario(input.valorUnitario());
        produto.setCodigo(input.codigo());
        produto.setQuantidadeEstoque(input.quantidadeEstoque());
        produto.setDescricao(input.descricao());
        produto.setCategoria(categoria);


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

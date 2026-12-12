package com.samuel.lojaPOO.service;

import com.samuel.lojaPOO.dtos.requests.inputs.produto.ProdutoInput;
import com.samuel.lojaPOO.dtos.responses.exceptions.RecursoNaoEncontradoException;
import com.samuel.lojaPOO.dtos.responses.successresponses.produto.ProdutoResponse;
import com.samuel.lojaPOO.mappers.produto.ProdutoMapper;
import com.samuel.lojaPOO.model.produto.Produto;
import com.samuel.lojaPOO.repository.ProdutoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class ProdutoService {

    private final ProdutoRepository produtoRepository;
    private final ProdutoMapper produtoMapper;

    ProdutoService(ProdutoRepository produtoRepository, ProdutoMapper produtoMapper) {
        this.produtoRepository = produtoRepository;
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
        Produto produtoMapped = produtoMapper.mapToProduto(input);
        Produto produtoSalvo = produtoRepository.save(produtoMapped);

        return new ProdutoResponse(
                produtoSalvo.getId(), produtoSalvo.getCodigo(), produtoSalvo.getNome(), produtoSalvo.getValorUnitario()
        );
    }

    public void excluirProduto(UUID id) {
        buscarProdutoPorID(id);
        produtoRepository.deleteById(id);
    }
}

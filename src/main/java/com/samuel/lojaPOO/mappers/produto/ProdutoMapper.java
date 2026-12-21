package com.samuel.lojaPOO.mappers.produto;

import com.samuel.lojaPOO.dtos.requests.inputs.produto.ProdutoInput;
import com.samuel.lojaPOO.dtos.responses.successresponses.produto.ProdutoResponse;
import com.samuel.lojaPOO.model.categoria.Categoria;
import com.samuel.lojaPOO.model.produto.Produto;
import org.springframework.stereotype.Component;


@Component
public class ProdutoMapper {

    public Produto mapToProduto(ProdutoInput produtoDTO, Categoria categoria) {
        Produto produto = new Produto();
        produto.setNome(produtoDTO.nome());
        produto.setCodigo(produtoDTO.codigo());
        produto.setDescricao(produtoDTO.descricao());
        produto.setValorUnitario(produtoDTO.valorUnitario());
        produto.setQuantidadeEstoque(produtoDTO.quantidadeEstoque());
        produto.setCategoria(categoria);

        System.out.println("função mappedToProduto = " + produto.toString());

        return produto;
    }

    public ProdutoResponse mapToProdutoResponse(Produto produto){
        return new ProdutoResponse(
              produto.getId(),
              produto.getCodigo(),
              produto.getNome(),
              produto.getValorUnitario(),
              produto.getCategoria()
        );
    }
}

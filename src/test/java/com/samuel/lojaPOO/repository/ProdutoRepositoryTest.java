package com.samuel.lojaPOO.repository;

import com.samuel.lojaPOO.model.produto.Produto;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;
import java.util.UUID;

/*
 * Classe criada para testes relacionados ao produto
 *
 * */

@SpringBootTest
public class ProdutoRepositoryTest {

    @Autowired
    ProdutoRepository repository;

    @Test
    public void salvarTest() {
        Produto produto = new Produto();
        produto.setNome("Notebook");
        produto.setCodigo("INF-02");
        produto.setDescricao("Teste Produto");
        produto.setValorUnitario(BigDecimal.valueOf(4500.90));
        produto.setQuantidadeEstoque(200);
        produto.set

        Produto produtoSalvo = repository.save(produto);
        System.out.println("Produto salvo: " + produtoSalvo.toString());
    }

    @Test
    public void excluirTest() {
        repository.deleteById(UUID.fromString("e43a89f5-11d4-4a14-90c1-9c45c4e46de4"));
    }
}

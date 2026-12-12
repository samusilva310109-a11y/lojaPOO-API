package com.samuel.lojaPOO.repository;

import com.samuel.lojaPOO.model.produto.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ProdutoRepository extends JpaRepository<Produto, UUID> {
}

package com.samuel.lojaPOO.model.produto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.samuel.lojaPOO.model.carrinho.ItemCarrinho;
import com.samuel.lojaPOO.model.categoria.Categoria;
import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(name = "tbl_produto")
@Data
public class Produto {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    private String codigo;

    @Column(nullable = false, length = 100)
    private String nome;

    @Column(precision = 8, scale = 2)
    private BigDecimal valorUnitario = BigDecimal.ZERO;

    @Column(name = "qtde_estoque", nullable = false)
    private Integer quantidadeEstoque = 0;

    @Column(nullable = false)
    private String descricao;

    @OneToOne(mappedBy = "produto")
    @JsonIgnore
    private ItemCarrinho itemCarrinho;

    @ManyToOne
    @JoinColumn(name = "id_categoria")
    private Categoria categoria;
}

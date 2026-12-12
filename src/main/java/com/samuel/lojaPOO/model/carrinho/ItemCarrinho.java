package com.samuel.lojaPOO.model.carrinho;

import com.samuel.lojaPOO.model.produto.Produto;
import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(name = "tbl_item_carrinho")
@Data
public class ItemCarrinho {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private Integer qtdeProduto;

    @Column(precision = 9, scale = 2)
    private BigDecimal subtotal;

    @OneToOne
    @JoinColumn(name = "id_produto")
    private Produto produto;

    @ManyToOne
    @JoinColumn(name = "id_carrinho")
    private Carrinho carrinho;
}

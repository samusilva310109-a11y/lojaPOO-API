package com.samuel.lojaPOO.model.carrinho;

import com.samuel.lojaPOO.model.usuario.Usuario;
import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "tbl_carrinho")
@Data
public class Carrinho {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private Integer qtdeProdutos;

    @Column(precision = 11, scale = 2)
    private BigDecimal valorTotal;

    @OneToOne
    @JoinColumn(name = "id_usuario")
    private Usuario usuario;

    @OneToMany(mappedBy = "carrinho")
    private List<ItemCarrinho> itemCarrinho;
}


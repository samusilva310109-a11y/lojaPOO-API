package com.samuel.lojaPOO.model.categoria;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.samuel.lojaPOO.model.produto.Produto;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "tbl_categoria")
@Setter
@Getter
public class Categoria {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "categoria", length = 25)
    private String nome;

    @Column(length = 5)
    private String sigla;

    @OneToMany(mappedBy = "categoria")
    @JsonIgnore
    private List<Produto> produto;
}

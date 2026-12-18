package com.samuel.lojaPOO.model.categoria;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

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
}

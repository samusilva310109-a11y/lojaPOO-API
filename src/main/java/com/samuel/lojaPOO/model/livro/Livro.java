package com.samuel.lojaPOO.model.livro;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;
import java.util.UUID;

@Entity
@Table(
        name = "tbl_livro"
)
@Getter
@Setter
public class Livro {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(
            length = 80,
            nullable = false
    )
    private String titulo;

    @Column(
            length = 15,
            nullable = false
    )
    private String isbn;

    @Column(nullable = false)
    private Date dataPublicacao;
}

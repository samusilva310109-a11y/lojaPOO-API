package com.samuel.lojaPOO.model.autor;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;
import java.util.UUID;

@Entity
@Table(
 name = "tbl_autor",
 schema = "public" //Schema public é padrão, utilizado apenas por didática
)
@Getter
@Setter
public class Autor {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID) // Gera o valor do Id automaticamente
    private UUID id;

    @Column(length = 100, nullable = false)
    private String nome;

    @Column(unique = true)
    private String email;

    @Column(name = "data_nascimento", nullable = false)
    private Date dataNascimento;

    private String biografia;

    @Column(name = "id_nacionalidade", nullable = false)
    private  UUID idNacionalidade;

    @Column(name = "id_role", nullable = false)
    private  UUID idRole;
}

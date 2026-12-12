package com.samuel.lojaPOO.model.nacionalidade;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Entity
@Table(name = "tbl_nacionalidade")
@Getter
@Setter
public class Nacionalidade {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(length = 40, nullable = false)
    private String nacionalidade;
}

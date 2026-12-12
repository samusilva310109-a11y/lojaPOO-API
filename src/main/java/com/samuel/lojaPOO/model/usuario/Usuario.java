package com.samuel.lojaPOO.model.usuario;

import com.samuel.lojaPOO.model.carrinho.Carrinho;
import jakarta.annotation.Nullable;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.SoftDelete;
import org.hibernate.annotations.SoftDeleteType;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "tbl_usuario")
@Getter
@Setter
@SoftDelete(strategy = SoftDeleteType.TIMESTAMP, columnName = "data_desativacao")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false, length = 100)
    private String nome;

    @Column(nullable = false)
    private String email;

    private Boolean ativo = true;

    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private Instant dataAtivacao;

    @Nullable
    @Column(name = "data_desativacao", insertable = false, updatable = false)
    private Instant dataDesativacao;

    @OneToOne(mappedBy = "usuario")
    private Carrinho carrinho;
}


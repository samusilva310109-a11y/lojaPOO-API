package com.samuel.lojaPOO.repository.categoria;

import com.samuel.lojaPOO.model.categoria.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface CategoriaRepository extends JpaRepository<Categoria, UUID> {
}

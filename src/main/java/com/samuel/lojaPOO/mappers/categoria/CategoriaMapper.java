package com.samuel.lojaPOO.mappers.categoria;

import com.samuel.lojaPOO.dtos.requests.inputs.categoria.CategoriaInput;
import com.samuel.lojaPOO.dtos.responses.successresponses.categoria.CategoriaResponse;
import com.samuel.lojaPOO.model.categoria.Categoria;
import org.springframework.stereotype.Component;

@Component
public class CategoriaMapper {

    public Categoria maptToCategoria(CategoriaInput input) {
        Categoria categoria = new Categoria();
        categoria.setNome(input.nome());
        categoria.setSigla(input.sigla());
        return categoria;
    }

    public CategoriaResponse mapToResponse(Categoria categoria){
        return new CategoriaResponse(
                categoria.getId(),
                categoria.getNome(),
                categoria.getSigla()
        );
    }
}

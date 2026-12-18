package com.samuel.lojaPOO.service.categoria;

import com.samuel.lojaPOO.dtos.requests.inputs.categoria.CategoriaInput;
import com.samuel.lojaPOO.dtos.responses.exceptions.RecursoNaoEncontradoException;
import com.samuel.lojaPOO.dtos.responses.successresponses.categoria.CategoriaResponse;
import com.samuel.lojaPOO.mappers.categoria.CategoriaMapper;
import com.samuel.lojaPOO.model.categoria.Categoria;
import com.samuel.lojaPOO.repository.categoria.CategoriaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class CategoriaService {

    private final CategoriaRepository categoriaRepository;
    private final CategoriaMapper categoriaMapper;

    public CategoriaService(CategoriaRepository categoriaRepository, CategoriaMapper categoriaMapper) {
        this.categoriaRepository = categoriaRepository;
        this.categoriaMapper = categoriaMapper;
    }

    public Categoria buscarEntidadeCategoriaPorID(UUID id) {
        return categoriaRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("CATEGORIA NÃO ENCONTRADA"));
    }

    public CategoriaResponse cadastrarCategoria(CategoriaInput input) {
        Categoria categoria = categoriaMapper.maptToCategoria(input);
        Categoria categoriaSalva = categoriaRepository.save(categoria);

        return new CategoriaResponse(
                categoriaSalva.getId(),
                categoriaSalva.getNome(),
                categoriaSalva.getSigla()
        );
    }

    public CategoriaResponse buscarCategoriaPorID(UUID id) {
        Categoria categoria = buscarEntidadeCategoriaPorID(id);

        return new CategoriaResponse(
                categoria.getId(),
                categoria.getNome(),
                categoria.getSigla()
        );
    }

    public List<CategoriaResponse> listarCategorias() {
        return categoriaRepository.findAll()
                .stream()
                .map(categoriaMapper::mapToResponse)
                .toList();
    }

    public CategoriaResponse atualizarCategoria(CategoriaInput input, UUID id) {
        Categoria categoria = categoriaRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("CATEGORIA NÃO ENCONTRADA"));

        categoria.setNome(input.nome());
        categoria.setSigla(input.sigla());

        Categoria categoriaAtualizada = categoriaRepository.save(categoria);

        return new CategoriaResponse(
                categoriaAtualizada.getId(),
                categoriaAtualizada.getNome(),
                categoriaAtualizada.getSigla()
        );
    }

    public void excluirCategoria(UUID id) {
        buscarCategoriaPorID(id);
        categoriaRepository.deleteById(id);
    }
}

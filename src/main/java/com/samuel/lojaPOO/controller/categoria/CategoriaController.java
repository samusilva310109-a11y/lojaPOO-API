package com.samuel.lojaPOO.controller.categoria;

import com.samuel.lojaPOO.dtos.requests.inputs.categoria.CategoriaInput;
import com.samuel.lojaPOO.dtos.responses.successresponses.ApiResponse;
import com.samuel.lojaPOO.dtos.responses.successresponses.categoria.CategoriaResponse;
import com.samuel.lojaPOO.service.categoria.CategoriaService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/categoria")
public class CategoriaController {

    private final CategoriaService categoriaService;

    public CategoriaController(CategoriaService categoriaService) {
        this.categoriaService = categoriaService;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<CategoriaResponse>> cadastrarCategoria(
            @RequestBody @Valid
            CategoriaInput input
    ) {
        CategoriaResponse response = categoriaService.cadastrarCategoria(input);

        return ApiResponse.created(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<CategoriaResponse>> buscarCategoriaPorID(@PathVariable UUID id) {
        CategoriaResponse response = categoriaService.buscarCategoriaPorID(id);

        return ApiResponse.ok(response);
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<CategoriaResponse>>> listarCategorias() {
        List<CategoriaResponse> response = categoriaService.listarCategorias();

        return ApiResponse.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<CategoriaResponse>> atualizarCategoria(
            @PathVariable
            UUID id,
            @RequestBody @Valid
            CategoriaInput input
    ) {
        CategoriaResponse response = categoriaService.atualizarCategoria(input, id);
        return ApiResponse.updated(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> excluirCategoria(@PathVariable UUID id) {
        categoriaService.excluirCategoria(id);
        return ApiResponse.deletedOk();
    }
}

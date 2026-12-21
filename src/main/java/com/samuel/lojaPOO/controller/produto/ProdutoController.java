package com.samuel.lojaPOO.controller.produto;

import com.samuel.lojaPOO.dtos.requests.inputs.produto.ProdutoInput;
import com.samuel.lojaPOO.dtos.responses.successresponses.ApiResponse;
import com.samuel.lojaPOO.dtos.responses.successresponses.produto.ProdutoResponse;
import com.samuel.lojaPOO.model.produto.Produto;
import com.samuel.lojaPOO.service.ProdutoService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/produto")
public class ProdutoController {

    private final ProdutoService produtoService;

    public ProdutoController(ProdutoService produtoService) {
        this.produtoService = produtoService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Produto> buscarProdutoPorID(@PathVariable UUID id) {
        return ResponseEntity.ok(produtoService.buscarProdutoPorID(id));
    }

    @GetMapping
    public ResponseEntity<List<Produto>> buscarProdutos() {
        return ResponseEntity.ok(produtoService.bucarProdutos());
    }

    @PostMapping
    public ResponseEntity<ApiResponse<ProdutoResponse>> cadastrarProduto(
            @RequestBody @Valid ProdutoInput input
    ) {
        ProdutoResponse produtoResponse = produtoService.adicionarProduto(input);

        return ApiResponse.created(
                produtoResponse
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<ProdutoResponse>> atualizarProduto(
            @PathVariable
            UUID id,
            @RequestBody @Valid
            ProdutoInput input
    ) {
        ProdutoResponse response = produtoService.atualizarProduto(id, input);

        return ApiResponse.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> excluirProduto(@PathVariable UUID id) {
        produtoService.excluirProduto(id);
        return ApiResponse.deletedOk();
    }

    @GetMapping(params = "categoria")
    public ResponseEntity<ApiResponse<List<ProdutoResponse>>> filtrarProdutosPorCategoria(
            @RequestParam(value = "categoria") String nomeCategoria
    ) {
        var responseList = produtoService.filtrarProdutosPorCategoria(nomeCategoria);
        return ApiResponse.ok(responseList);
    }
}

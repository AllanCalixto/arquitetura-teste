package br.com.calixto.arquitetura_teste.controller;

import br.com.calixto.arquitetura_teste.dto.request.ProdutoRequest;
import br.com.calixto.arquitetura_teste.dto.response.ProdutoResponse;
import br.com.calixto.arquitetura_teste.service.IProdutoService;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.List;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {

    private final IProdutoService iProdutoService;

    public ProdutoController(IProdutoService iProdutoService) {
        this.iProdutoService = iProdutoService;
    }

    @PostMapping
    @Transactional
    public ResponseEntity<ProdutoResponse> create(@RequestBody @Valid ProdutoRequest produtoRequest, UriComponentsBuilder uriComponentsBuilder) {
        var produto = iProdutoService.save(produtoRequest);
        var uri = uriComponentsBuilder.path("/produtos/{id}").buildAndExpand(produto.id()).toUri();
        return ResponseEntity.created(uri).body(produto);
    }

    @GetMapping
    public ResponseEntity<List<ProdutoResponse>> findAll() {
        return ResponseEntity.ok(iProdutoService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProdutoResponse> findById(@PathVariable Integer id){
        return ResponseEntity.ok(iProdutoService.findById(id));
    }

}

package com.centroweg.OneToMany.controller;

import com.centroweg.OneToMany.dto.produto.ProdutoRequisicao;
import com.centroweg.OneToMany.dto.produto.ProdutoResposta;
import com.centroweg.OneToMany.service.ProdutoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/produto")
@RestController
@RequiredArgsConstructor
public class ProdutoController {

    private final ProdutoService produtoService;

    @PostMapping
    public ProdutoResposta registrarProduto(@Valid @RequestBody ProdutoRequisicao produtoRequisicao){
        return produtoService.registrarProduto(produtoRequisicao);
    }

    @GetMapping
    public List<ProdutoResposta> listarTodos(){
        return produtoService.listarTodos();
    }

    @GetMapping("/nomeProduto/{nomeProduto}")
    public ProdutoResposta buscarPorNome(@PathVariable String nomeProduto){
        return produtoService.buscarPorNome(nomeProduto);
    }

    @GetMapping("/nomeCategoria/{nomeCategoria}")
    public List<ProdutoResposta> listarPorCategoria(@PathVariable String nomeCategoria){
        return produtoService.listarProdutosPorNomeCategoria(nomeCategoria);
    }

    @GetMapping("/{id}/{nomeProduto}")
    public ProdutoResposta buscarPorIdNome(
            @PathVariable Long id,
            @PathVariable String nomeProduto) {

        return produtoService.buscarPorIdNome(id, nomeProduto);
    }

}

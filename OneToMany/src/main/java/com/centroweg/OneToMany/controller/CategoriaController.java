package com.centroweg.OneToMany.controller;

import com.centroweg.OneToMany.dto.categoria.CategoriaRequisicao;
import com.centroweg.OneToMany.dto.categoria.CategoriaResposta;
import com.centroweg.OneToMany.dto.produto.ProdutoRequisicao;
import com.centroweg.OneToMany.model.Categoria;
import com.centroweg.OneToMany.service.CategoriaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/categoria")
public class CategoriaController {

    private final CategoriaService categoriaService;

    @PostMapping
    public CategoriaResposta  registrarCategoria(@Valid @RequestBody CategoriaRequisicao categoriaRequisicao){
        return categoriaService.registrarCategoria(categoriaRequisicao);
    }

    @GetMapping
    public List<CategoriaResposta> listarTodos(){
        return categoriaService.listarTodos();
    }

    @GetMapping("/{id}")
    public CategoriaResposta listarPorCategoria(@PathVariable Long id){
        return categoriaService.listarPorId(id);
    }
}

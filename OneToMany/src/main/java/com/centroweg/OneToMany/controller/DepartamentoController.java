package com.centroweg.OneToMany.controller;

import com.centroweg.OneToMany.dto.departamento.DepartamentoRequisicao;
import com.centroweg.OneToMany.dto.departamento.DepartamentoResposta;
import com.centroweg.OneToMany.service.DepartamentoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/departamento")
@RequiredArgsConstructor
public class DepartamentoController {

    private final DepartamentoService departamentoService;

    @PostMapping
    public DepartamentoResposta registrarDepartamento(@Valid @RequestBody DepartamentoRequisicao departamentoRequisicao){
        return departamentoService.registrarDepartamento(departamentoRequisicao);
    }

    @GetMapping
    public List<DepartamentoResposta> buscarTodos(){
        return departamentoService.listarTodos();
    }

    @GetMapping("/{id}")
    public DepartamentoResposta buscarPorId(@PathVariable Long id){
        return departamentoService.buscarPorId(id);
    }
}

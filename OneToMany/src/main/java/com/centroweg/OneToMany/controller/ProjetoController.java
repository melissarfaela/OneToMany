package com.centroweg.OneToMany.controller;

import com.centroweg.OneToMany.dto.curso.TarefaResposta;
import com.centroweg.OneToMany.dto.professor.ProjetoRequisicao;
import com.centroweg.OneToMany.dto.professor.ProjetoResposta;
import com.centroweg.OneToMany.service.ProjetoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/projeto")
public class ProjetoController {

    private final ProjetoService projetoService;

    @PostMapping
    public ProjetoResposta registrarProjeto(@Valid @RequestBody ProjetoRequisicao professorRequisicao){
        return projetoService.resgistrarProjeto(professorRequisicao);
    }

    @GetMapping()
    public List<ProjetoResposta> listarTodos() {
        return projetoService.listarTodos();
    }

    @GetMapping("/{id}/{nomeCurso}")
    public ProjetoResposta buscarPorIdNome(@PathVariable Long id, @PathVariable String nomeProjeto) {
        return projetoService.buscarPorIdNome(id, nomeProjeto);
    }
}

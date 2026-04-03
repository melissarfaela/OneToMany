package com.centroweg.OneToMany.controller;

import com.centroweg.OneToMany.dto.curso.TarefaRequisicao;
import com.centroweg.OneToMany.dto.curso.TarefaResposta;
import com.centroweg.OneToMany.service.TarefaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/tarefa")
public class TarefaController {

    private final TarefaService tarefaService;

    @PostMapping
    public TarefaResposta registrarCurso(@Valid @RequestBody TarefaRequisicao tarefaRequisicao){
        return tarefaService.registrarTarefa(tarefaRequisicao);
    }

    @GetMapping()
    public List<TarefaResposta> listarTodos() {
        return tarefaService.listarTodos();
    }

    @GetMapping("/nomeProjeto/{nomeProjeto}")
    public List<TarefaResposta> listartarefasPorProjetos(@PathVariable String nomeProjeto) {
        return tarefaService.listarPorProjeto(nomeProjeto);
    }

    @GetMapping("/{id}")
    public TarefaResposta buscarPorId(@PathVariable Long id) {
        return tarefaService.buscarPorId(id);
    }
}

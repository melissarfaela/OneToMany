package com.centroweg.OneToMany.controller;

import com.centroweg.OneToMany.dto.curso.CursoRequisicao;
import com.centroweg.OneToMany.dto.curso.CursoResposta;
import com.centroweg.OneToMany.service.CursoService;
import jakarta.validation.Valid;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/curso")
public class CursoController {

    private final CursoService cursoService;

    @PostMapping
    public CursoResposta registrarCurso(@Valid @RequestBody CursoRequisicao cursoRequisicao){
        return cursoService.registrarCurso(cursoRequisicao);
    }

    @GetMapping()
    public List<CursoResposta> listarTodos() {
        return cursoService.listarCurso();
    }

    @GetMapping("/nomeProfessor/{nomeProfessor}")
    public List<CursoResposta> listarCursosPorNomeProfessor(@PathVariable String nomeProfessor) {
        return cursoService.listarPorProfessor(nomeProfessor);
    }

    @GetMapping("/{id}")
    public CursoResposta buscarPorId(@PathVariable Long id) {
        return cursoService.buscarPorId(id);
    }

    @GetMapping("/{id}/{nomeCurso}")
    public CursoResposta buscarPorIdNome(@PathVariable Long id, @PathVariable String nomeCurso) {
        return cursoService.buscarPorIdNome(id, nomeCurso);
    }

    @GetMapping("/professor/{id}")
    public List<CursoResposta> buscarPorIdProfessor(@PathVariable Long id) {
        return cursoService.listarPorIdProfessor(id);
    }
}

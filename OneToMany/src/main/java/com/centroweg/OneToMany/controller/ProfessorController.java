package com.centroweg.OneToMany.controller;

import com.centroweg.OneToMany.dto.curso.CursoResposta;
import com.centroweg.OneToMany.dto.professor.ProfessorRequisicao;
import com.centroweg.OneToMany.dto.professor.ProfessorResposta;
import com.centroweg.OneToMany.service.ProfessorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/professor")
public class ProfessorController {

    private final ProfessorService professorService;

    @PostMapping
    public ProfessorResposta registrarProfessor(@Valid @RequestBody ProfessorRequisicao professorRequisicao){
        return professorService.registrarProfessor(professorRequisicao);
    }

    @GetMapping()
    public List<ProfessorResposta> listarTodos() {
        return professorService.listarProfessor();
    }
}

package com.centroweg.OneToMany.controller;

import com.centroweg.OneToMany.dto.funcionario.FuncionarioRequisicao;
import com.centroweg.OneToMany.dto.funcionario.FuncionarioResposta;
import com.centroweg.OneToMany.service.FuncionarioService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/funcionario")
@RequiredArgsConstructor
public class FuncionarioController {

    private final FuncionarioService funcionarioService;

    @PostMapping
    public FuncionarioResposta registrarFuncionario(@Valid @RequestBody FuncionarioRequisicao funcionarioRequisicao){
        return funcionarioService.registrarFuncionario(funcionarioRequisicao);
    }

    @GetMapping
    public List<FuncionarioResposta> listarTodosFuncionarios(@RequestBody FuncionarioRequisicao funcionarioRequisicao){
        return funcionarioService.listarTodos();
    }

    @GetMapping("/{id}")
    public FuncionarioResposta listarPorId(@PathVariable Long id){
        return funcionarioService.buscarPorId(id);
    }

    @GetMapping("/nome/{nomeFuncionario}")
    public FuncionarioResposta buscarPorNome(@PathVariable String nomeFuncionario){
        return funcionarioService.buscarPorNome(nomeFuncionario);
    }

    @GetMapping("/departamento/{id}")
    public List<FuncionarioResposta> buscarPorDepartamento(@PathVariable Long id){
        return funcionarioService.buscarPorDepartamento(id);
    }

}

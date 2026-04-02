package com.centroweg.OneToMany.dto.funcionario;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public record FuncionarioRequisicao(
        @NotBlank
        String nomeFuncionario,
        @Email @NotBlank
        String emailFuncionario,
        @Positive
        Long departamentoId
){
}

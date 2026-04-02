package com.centroweg.OneToMany.dto.funcionario;

public record FuncionarioResposta(
        Long id,
        String nomeFuncionario,
        String emailFuncionario,
        Long departamentoId

) {
}

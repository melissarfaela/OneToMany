package com.centroweg.OneToMany.dto.curso;

public record TarefaResposta(
        Long id,
        String objetivo,
        Long idProjeto,
        String nomeProjeto
) {
}

package com.centroweg.OneToMany.dto.curso;

import jakarta.validation.constraints.NotBlank;

public record TarefaRequisicao(
        @NotBlank
        String objetivo,
        Long idProjeto
) {
}

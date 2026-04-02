package com.centroweg.OneToMany.dto.curso;

import jakarta.validation.constraints.NotBlank;

public record CursoRequisicao(
        @NotBlank
        String nomeCurso,
        Long idProfessor
) {
}

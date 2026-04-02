package com.centroweg.OneToMany.dto.professor;

import jakarta.validation.constraints.NotBlank;

public record ProfessorRequisicao(
        @NotBlank
        String nomeProfessor
) {
}

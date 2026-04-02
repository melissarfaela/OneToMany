package com.centroweg.OneToMany.dto.departamento;

import jakarta.validation.constraints.NotBlank;

public record DepartamentoRequisicao(
        @NotBlank
        String nomeDepartamento,
        @NotBlank
        String responsavelDepartamento
) {
}

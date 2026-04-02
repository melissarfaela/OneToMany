package com.centroweg.OneToMany.dto.cliente;

import jakarta.validation.constraints.NotBlank;

public record ClienteRequisicao(
        @NotBlank
        String nomeCliente,
        @NotBlank
        String telefone
){
}

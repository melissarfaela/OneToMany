package com.centroweg.OneToMany.dto.pedido;

import com.centroweg.OneToMany.model.Cliente;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public record PedidoRequisicao(
        @Positive
        int quantidade,
        @Positive
        double preco,
        Long idCliente
) {
}

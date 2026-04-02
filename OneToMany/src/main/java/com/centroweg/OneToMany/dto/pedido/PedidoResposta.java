package com.centroweg.OneToMany.dto.pedido;

import com.centroweg.OneToMany.model.Cliente;

public record PedidoResposta(
        Long id,
        int quantidade,
        double preco,
        Long idClient,
        String nomeCliente
){
}

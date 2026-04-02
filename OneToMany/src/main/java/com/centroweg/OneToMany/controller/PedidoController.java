package com.centroweg.OneToMany.controller;

import com.centroweg.OneToMany.dto.pedido.PedidoRequisicao;
import com.centroweg.OneToMany.dto.pedido.PedidoResposta;
import com.centroweg.OneToMany.service.PedidoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/pedidos")
@RequiredArgsConstructor
@RestController
public class PedidoController {

    private final PedidoService pedidoService;

    @PostMapping
    public PedidoResposta registrarPedido(@Valid @RequestBody PedidoRequisicao pedidoRequisicao){
        return pedidoService.registrarPedido(pedidoRequisicao);
    }

    @GetMapping("/{id}")
    public PedidoResposta buscarPorId(@PathVariable Long id){
        return pedidoService.buscarPorId(id);
    }

    @GetMapping("/clientePedido/{nomeCliente}")
    public List<PedidoResposta> buscarPorNomeCliente(@PathVariable String nomeCliente){
        return pedidoService.buscarPorNomeCliente(nomeCliente);
    }
}

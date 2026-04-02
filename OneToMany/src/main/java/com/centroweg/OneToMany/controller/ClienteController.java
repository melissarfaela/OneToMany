package com.centroweg.OneToMany.controller;

import com.centroweg.OneToMany.dto.cliente.ClienteRequisicao;
import com.centroweg.OneToMany.dto.cliente.ClienteResposta;
import com.centroweg.OneToMany.model.Cliente;
import com.centroweg.OneToMany.service.ClienteService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/clientes")
@RequiredArgsConstructor
public class ClienteController {

    private final ClienteService clienteService;

    @PostMapping
    public ClienteResposta registrarCLiente(@Valid @RequestBody ClienteRequisicao clienteRequisicao){
        return clienteService.registrarCliente(clienteRequisicao);
    }

    @GetMapping
    public List<ClienteResposta> listarTodos(){
        return clienteService.listarClientes();
    }

    @GetMapping("/{id}")
    public ClienteResposta buscarPorId(@PathVariable Long id){
        return clienteService.buscarPorId(id);
    }

    @GetMapping("/nomeCliente/{nomeCliente}")
    public ClienteResposta buscarPorNome(@PathVariable String nomeCliente){
        return clienteService.buscarPorNome(nomeCliente);
    }
}

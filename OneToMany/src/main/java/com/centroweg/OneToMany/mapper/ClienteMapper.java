package com.centroweg.OneToMany.mapper;

import com.centroweg.OneToMany.dto.cliente.ClienteRequisicao;
import com.centroweg.OneToMany.dto.cliente.ClienteResposta;
import com.centroweg.OneToMany.model.Cliente;
import jakarta.persistence.Column;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class ClienteMapper {

    public Cliente paraEntidade(ClienteRequisicao clienteRequisicao){
        return new Cliente(
                clienteRequisicao.nomeCliente(),
                clienteRequisicao.telefone()
        );
    }

    public ClienteResposta paraResposta(Cliente cliente){
        return new ClienteResposta(
                cliente.getId(),
                cliente.getNomeCliente(),
                cliente.getTelefone()
        );
    }

    public List<ClienteResposta> paraListarResposta(List<Cliente> clientes){
        List<ClienteResposta> lista = new ArrayList<>();

        for (Cliente cliente : clientes){
            lista.add(paraResposta(cliente));
        }

        return lista;
    }
}

package com.centroweg.OneToMany.service;

import com.centroweg.OneToMany.dto.cliente.ClienteRequisicao;
import com.centroweg.OneToMany.dto.cliente.ClienteResposta;
import com.centroweg.OneToMany.mapper.ClienteMapper;
import com.centroweg.OneToMany.model.Cliente;
import com.centroweg.OneToMany.repository.ClienteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ClienteService {

    private final ClienteRepository clienteRepository;
    private final ClienteMapper clienteMapper;

    public ClienteResposta registrarCliente(ClienteRequisicao clienteRequisicao){
        Cliente cliente = clienteMapper.paraEntidade(clienteRequisicao);
        return clienteMapper.paraResposta(clienteRepository.save(cliente));
    }

    public List<ClienteResposta> listarClientes(){
        List<Cliente> clientes = clienteRepository.findAll();
        return clienteMapper.paraListarResposta(clientes);
    }

    public ClienteResposta buscarPorId(Long id){
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente não existe!"));
        return clienteMapper.paraResposta(cliente);
    }

    public ClienteResposta buscarPorNome(String nomeCliente){
        Cliente cliente = clienteRepository.findByNomeCliente(nomeCliente)
                .orElseThrow(() -> new RuntimeException("Cliente não existe!"));
        return clienteMapper.paraResposta(cliente);
    }


}

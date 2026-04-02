package com.centroweg.OneToMany.service;

import com.centroweg.OneToMany.dto.pedido.PedidoRequisicao;
import com.centroweg.OneToMany.dto.pedido.PedidoResposta;
import com.centroweg.OneToMany.mapper.PedidoMapper;
import com.centroweg.OneToMany.model.Cliente;
import com.centroweg.OneToMany.model.Pedido;
import com.centroweg.OneToMany.repository.ClienteRepository;
import com.centroweg.OneToMany.repository.PedidoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class PedidoService {

    private final PedidoRepository pedidoRepository;
    private final PedidoMapper pedidoMapper;
    private final ClienteRepository clienteRepository;

    public PedidoResposta registrarPedido(PedidoRequisicao pedidoRequisicao){
        Cliente cliente = clienteRepository.findById(pedidoRequisicao.idCliente())
                .orElseThrow(() -> new RuntimeException("Cliente não existe!"));
        Pedido pedido = pedidoMapper.paraEntidade(pedidoRequisicao);
        pedido.setCliente(cliente);
        return pedidoMapper.paraResposta(pedidoRepository.save(pedido));
    }

    public PedidoResposta buscarPorId(Long id){
        Pedido pedido = pedidoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pedido não existe!"));
        return pedidoMapper.paraResposta(pedido);
    }

    public List<PedidoResposta> buscarPorNomeCliente(String nomeCliente){
        List<Pedido> pedidos = pedidoRepository.findByClienteNomeClienteContainingIgnoreCase(nomeCliente);

        if (pedidos.isEmpty()){
            throw new RuntimeException("Não existe pedidos desse cliente!");
        }

        return pedidoMapper.paraListarResposta(pedidos);
    }

}

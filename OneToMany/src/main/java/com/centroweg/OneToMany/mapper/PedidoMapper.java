package com.centroweg.OneToMany.mapper;

import com.centroweg.OneToMany.dto.pedido.PedidoRequisicao;
import com.centroweg.OneToMany.dto.pedido.PedidoResposta;
import com.centroweg.OneToMany.model.Pedido;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class PedidoMapper {

    public Pedido paraEntidade(PedidoRequisicao pedidoRequisicao){
        return new Pedido(
                pedidoRequisicao.quantidade(),
                pedidoRequisicao.preco(),
                null
        );
    }

    public PedidoResposta paraResposta(Pedido pedido){
        return new PedidoResposta(
                pedido.getId(),
                pedido.getQuantidade(),
                pedido.getPreco(),
                pedido.getCliente().getId(),
                pedido.getCliente().getNomeCliente()
        );
    }

    public List<PedidoResposta> paraListarResposta(List<Pedido> pedidos){
        List<PedidoResposta> lista = new ArrayList<>();

        for (Pedido pedido: pedidos){
            lista.add(paraResposta(pedido));
        }

        return lista;
    }
}

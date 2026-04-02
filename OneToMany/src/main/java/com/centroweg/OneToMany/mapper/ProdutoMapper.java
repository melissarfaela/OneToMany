package com.centroweg.OneToMany.mapper;

import com.centroweg.OneToMany.dto.produto.ProdutoRequisicao;
import com.centroweg.OneToMany.dto.produto.ProdutoResposta;
import com.centroweg.OneToMany.model.Produto;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class ProdutoMapper {

    public Produto paraEntidade(ProdutoRequisicao produtoRequisicao){
        return new Produto(
                produtoRequisicao.nomeProduto(),
                produtoRequisicao.preco(),
                null
        );
    }

    public ProdutoResposta paraResposta(Produto produto){
        return new ProdutoResposta(
                produto.getId(),
                produto.getNomeProduto(),
                produto.getPreco(),
                produto.getCategoria().getId(),
                produto.getCategoria().getNomeCategoria()
        );
    }

    public List<ProdutoResposta> paraListarResposta(List<Produto> produtos){
        List<ProdutoResposta> lista = new ArrayList<>();

        for (Produto produto: produtos){
            lista.add(paraResposta(produto));
        }

        return lista;
    }
}

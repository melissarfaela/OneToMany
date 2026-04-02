package com.centroweg.OneToMany.mapper;

import com.centroweg.OneToMany.dto.categoria.CategoriaRequisicao;
import com.centroweg.OneToMany.dto.categoria.CategoriaResposta;
import com.centroweg.OneToMany.model.Categoria;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class CategoriaMapper {

    public Categoria paraEntidade(CategoriaRequisicao categoriaRequisicao){
        return new Categoria(
                categoriaRequisicao.nomeCategoria()
        );
    }

    public CategoriaResposta paraResposta(Categoria categoria){
        return new CategoriaResposta(
                categoria.getId(),
                categoria.getNomeCategoria()
        );
    }

    public List<CategoriaResposta> paraListarResposta(List<Categoria> categorias){
        List<CategoriaResposta> lista = new ArrayList<>();

        for (Categoria categoria: categorias){
            lista.add(paraResposta(categoria));
        }

        return lista;
    }
}

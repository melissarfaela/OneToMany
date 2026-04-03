package com.centroweg.OneToMany.mapper;

import com.centroweg.OneToMany.dto.professor.ProjetoRequisicao;
import com.centroweg.OneToMany.dto.professor.ProjetoResposta;
import com.centroweg.OneToMany.model.Projeto;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class ProjetoMapper {

    public Projeto paraEntidade(ProjetoRequisicao projetoRequisicao){
        return new Projeto(
                projetoRequisicao.nomeProjeto()
        );
    }

    public ProjetoResposta paraResposta(Projeto projeto){
        return new ProjetoResposta(
                projeto.getId(),
                projeto.getNomeProjeto()
        );
    }

    public List<ProjetoResposta> paraListaResposta(List<Projeto> projetos){
        List<ProjetoResposta> lista = new ArrayList<>();

        for (Projeto projeto: projetos){
            lista.add(paraResposta(projeto));
        }

        return lista;
    }
}

package com.centroweg.OneToMany.mapper;

import com.centroweg.OneToMany.dto.curso.TarefaRequisicao;
import com.centroweg.OneToMany.dto.curso.TarefaResposta;
import com.centroweg.OneToMany.model.Tarefas;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class TarefasMapper {

    public Tarefas paraEntidade(TarefaRequisicao tarefaRequisicao){
        return new Tarefas(
                tarefaRequisicao.objetivo(),
                null
        );
    }

    public TarefaResposta paraResposta(Tarefas tarefas){
        return new TarefaResposta(
                tarefas.getId(),
                tarefas.getObjetivo(),
                tarefas.getProjeto().getId(),
                tarefas.getProjeto().getNomeProjeto()
        );
    }

    public List<TarefaResposta> paraListaResposta(List<Tarefas> tarefas){
        List<TarefaResposta> lista = new ArrayList<>();

        for (Tarefas tarefa: tarefas){
            lista.add(paraResposta(tarefa));
        }

        return lista;
    }
}

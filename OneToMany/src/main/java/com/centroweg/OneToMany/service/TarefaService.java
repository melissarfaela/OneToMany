package com.centroweg.OneToMany.service;

import com.centroweg.OneToMany.dto.curso.TarefaRequisicao;
import com.centroweg.OneToMany.dto.curso.TarefaResposta;
import com.centroweg.OneToMany.mapper.TarefasMapper;
import com.centroweg.OneToMany.model.Tarefas;
import com.centroweg.OneToMany.model.Projeto;
import com.centroweg.OneToMany.repository.TarefaRepository;
import com.centroweg.OneToMany.repository.ProjetoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TarefaService {

    private final TarefaRepository tarefaRepository;
    private final TarefasMapper tarefasMapper;
    private final ProjetoRepository projetoRepository;

    public TarefaResposta registrarTarefa(TarefaRequisicao tarefaRequisicao){
        Projeto projeto = projetoRepository.findById(tarefaRequisicao.idProjeto())
                .orElseThrow(() -> new RuntimeException("projeto não existe!"));
        Tarefas tarefas = tarefasMapper.paraEntidade(tarefaRequisicao);
        tarefas.setProjeto(projeto);
        return tarefasMapper.paraResposta(tarefaRepository.save(tarefas));
    }

    public List<TarefaResposta> listarTodos(){
        List<Tarefas> tarefas = tarefaRepository.findAll();
        return tarefasMapper.paraListaResposta(tarefas);
    }

    public List<TarefaResposta> listarPorProjeto(String nomeProjeto){
        List<Tarefas> tarefas = tarefaRepository.findByProjetoNomeProjetoContainingIgnoreCase(nomeProjeto);

        if (tarefas.isEmpty()){
            throw new RuntimeException("Não existe tarefa vinculado a esse projeto!");
        }

        return tarefasMapper.paraListaResposta(tarefas);
    }

    public TarefaResposta buscarPorId(Long id) {
        Tarefas tarefas =  tarefaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("tarefa não existe!"));
        return tarefasMapper.paraResposta(tarefas);
    }
}

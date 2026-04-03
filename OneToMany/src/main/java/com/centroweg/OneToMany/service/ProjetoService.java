package com.centroweg.OneToMany.service;

import com.centroweg.OneToMany.dto.professor.ProjetoRequisicao;
import com.centroweg.OneToMany.dto.professor.ProjetoResposta;
import com.centroweg.OneToMany.mapper.ProjetoMapper;
import com.centroweg.OneToMany.model.Projeto;
import com.centroweg.OneToMany.repository.ProjetoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProjetoService {

    private final ProjetoRepository projetoRepository;
    private final ProjetoMapper projetoMapper;

    public ProjetoResposta resgistrarProjeto(ProjetoRequisicao projetoRequisicao){
        Projeto professor = projetoMapper.paraEntidade(projetoRequisicao);
        return projetoMapper.paraResposta(projetoRepository.save(professor));
    }

    public List<ProjetoResposta> listarTodos(){
        List<Projeto> projetos = projetoRepository.findAll();
        return projetoMapper.paraListaResposta(projetos);
    }

    public ProjetoResposta buscarPorIdNome(Long id, String nomeProjeto) {
        Projeto projeto =  projetoRepository.findByIdAndNomeProjeto(id, nomeProjeto)
                .orElseThrow(() -> new RuntimeException("Projeto não existe!"));
        return projetoMapper.paraResposta(projeto);
    }
}

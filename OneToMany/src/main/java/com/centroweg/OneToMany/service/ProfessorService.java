package com.centroweg.OneToMany.service;

import com.centroweg.OneToMany.dto.curso.CursoResposta;
import com.centroweg.OneToMany.dto.professor.ProfessorRequisicao;
import com.centroweg.OneToMany.dto.professor.ProfessorResposta;
import com.centroweg.OneToMany.mapper.ProfessorMapper;
import com.centroweg.OneToMany.model.Curso;
import com.centroweg.OneToMany.model.Professor;
import com.centroweg.OneToMany.repository.ProfessorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProfessorService {

    private final ProfessorRepository professorRepository;
    private final ProfessorMapper professorMapper;

    public ProfessorResposta registrarProfessor(ProfessorRequisicao professorRequisicao){
        Professor professor = professorMapper.paraEntidade(professorRequisicao);
        return professorMapper.paraResposta(professorRepository.save(professor));
    }

    public List<ProfessorResposta> listarProfessor(){
        List<Professor> professores = professorRepository.findAll();
        return professorMapper.paraListaResposta(professores);
    }
}

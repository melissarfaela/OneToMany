package com.centroweg.OneToMany.mapper;

import com.centroweg.OneToMany.dto.professor.ProfessorRequisicao;
import com.centroweg.OneToMany.dto.professor.ProfessorResposta;
import com.centroweg.OneToMany.model.Professor;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class ProfessorMapper {

    public Professor paraEntidade(ProfessorRequisicao professorRequisicao){
        return new Professor(
                professorRequisicao.nomeProfessor()
        );
    }

    public ProfessorResposta paraResposta(Professor professor){
        return new ProfessorResposta(
                professor.getId(),
                professor.getNomeProfessor()
        );
    }

    public List<ProfessorResposta> paraListaResposta(List<Professor> professores){
        List<ProfessorResposta> lista = new ArrayList<>();

        for (Professor professor: professores){
            lista.add(paraResposta(professor));
        }

        return lista;
    }
}

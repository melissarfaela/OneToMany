package com.centroweg.OneToMany.mapper;

import com.centroweg.OneToMany.dto.curso.CursoRequisicao;
import com.centroweg.OneToMany.dto.curso.CursoResposta;
import com.centroweg.OneToMany.model.Curso;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class CursoMapper {

    public Curso paraEntidade(CursoRequisicao cursoRequisicao){
        return new Curso(
                cursoRequisicao.nomeCurso(),
                null
        );
    }

    public CursoResposta paraResposta(Curso curso){
        return new CursoResposta(
                curso.getId(),
                curso.getNomeCurso(),
                curso.getProfessor().getId(),
                curso.getProfessor().getNomeProfessor()
        );
    }

    public List<CursoResposta> paraListaResposta(List<Curso> cursos){
        List<CursoResposta> lista = new ArrayList<>();

        for (Curso curso: cursos){
            lista.add(paraResposta(curso));
        }

        return lista;
    }
}

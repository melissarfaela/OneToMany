package com.centroweg.OneToMany.service;

import com.centroweg.OneToMany.dto.curso.CursoRequisicao;
import com.centroweg.OneToMany.dto.curso.CursoResposta;
import com.centroweg.OneToMany.mapper.CursoMapper;
import com.centroweg.OneToMany.model.Curso;
import com.centroweg.OneToMany.model.Professor;
import com.centroweg.OneToMany.repository.CursoRepository;
import com.centroweg.OneToMany.repository.ProfessorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CursoService {

    private final CursoRepository cursoRepository;
    private final CursoMapper cursoMapper;
    private final ProfessorRepository professorRepository;

    public CursoResposta registrarCurso(CursoRequisicao cursoRequisicao){
        Professor professor = professorRepository.findById(cursoRequisicao.idProfessor())
                .orElseThrow(() -> new RuntimeException("Professor não existe!"));
        Curso curso = cursoMapper.paraEntidade(cursoRequisicao);
        curso.setProfessor(professor);
        return cursoMapper.paraResposta(cursoRepository.save(curso));
    }

    public List<CursoResposta> listarCurso(){
        List<Curso> cursos = cursoRepository.findAll();
        return cursoMapper.paraListaResposta(cursos);
    }

    public List<CursoResposta> listarPorProfessor(String nomeProfessor){
        List<Curso> cursos = cursoRepository.findByProfessorNomeProfessorContainingIgnoreCase(nomeProfessor);

        if (cursos.isEmpty()){
            throw new RuntimeException("Não existe curso vinculado a esse professor!");
        }

        return cursoMapper.paraListaResposta(cursos);
    }

    public CursoResposta buscarPorId(Long id) {
        Curso curso =  cursoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produto não existe!"));
        return cursoMapper.paraResposta(curso);
    }

    public CursoResposta buscarPorIdNome(Long id, String nomeCurso) {
        Curso curso = cursoRepository.findByIdAndNomeCurso(id, nomeCurso)
                .orElseThrow(() -> new RuntimeException("Produto não existe!"));
        return cursoMapper.paraResposta(curso);
    }

    public List<CursoResposta> listarPorIdProfessor(Long idProfessor){
        List<Curso> cursos = cursoRepository.findByProfessorId(idProfessor);

        if (cursos.isEmpty()){
            throw new RuntimeException("Não existe curso vinculado a esse professor!");
        }

        return cursoMapper.paraListaResposta(cursos);
    }


}

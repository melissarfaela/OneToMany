package com.centroweg.OneToMany.repository;

import com.centroweg.OneToMany.model.Curso;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CursoRepository extends JpaRepository<Curso, Long> {

    List<Curso> findByProfessorNomeProfessorContainingIgnoreCase(String nomeProfessor);
    List<Curso> findByProfessorId(Long id);
    Optional<Curso> findByIdAndNomeCurso(Long id, String nomeCurso);


}

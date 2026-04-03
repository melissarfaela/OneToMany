package com.centroweg.OneToMany.repository;

import com.centroweg.OneToMany.model.Projeto;
import com.centroweg.OneToMany.model.Tarefas;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ProjetoRepository extends JpaRepository<Projeto, Long> {

    Optional<Projeto> findByIdAndNomeProjeto(Long id, String nomeProjeto);

}

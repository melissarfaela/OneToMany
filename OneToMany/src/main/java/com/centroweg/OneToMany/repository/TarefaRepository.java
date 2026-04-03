package com.centroweg.OneToMany.repository;

import com.centroweg.OneToMany.model.Tarefas;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface TarefaRepository extends JpaRepository<Tarefas, Long> {

    List<Tarefas> findByProjetoNomeProjetoContainingIgnoreCase(String nomeProjeto);
}

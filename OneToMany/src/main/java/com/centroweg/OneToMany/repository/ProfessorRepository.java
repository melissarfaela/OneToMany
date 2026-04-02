package com.centroweg.OneToMany.repository;

import com.centroweg.OneToMany.model.Professor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProfessorRepository extends JpaRepository<Professor, Long> {
}

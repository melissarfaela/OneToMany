package com.centroweg.OneToMany.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class Professor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, name = "nome_professor")
    private String nomeProfessor;

    @OneToMany(mappedBy = "professor")
    private List<Curso> cursos;

    public Professor(String nomeProfessor) {
        this.nomeProfessor = nomeProfessor;
    }
}

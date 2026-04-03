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
public class Projeto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, name = "nome_projeto")
    private String nomeProjeto;

    @OneToMany(mappedBy = "projeto")
    private List<Tarefas> tarefas;

    public Projeto(String nomeProjeto) {
        this.nomeProjeto = nomeProjeto;
    }
}

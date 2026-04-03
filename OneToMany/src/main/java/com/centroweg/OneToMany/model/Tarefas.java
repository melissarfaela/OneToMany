package com.centroweg.OneToMany.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class Tarefas {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String objetivo;

    @ManyToOne
    private Projeto projeto;

    public Tarefas(String objetivo, Projeto projeto) {
        this.objetivo = objetivo;
        this.projeto = projeto;
    }
}

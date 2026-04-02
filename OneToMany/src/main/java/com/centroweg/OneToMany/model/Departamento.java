package com.centroweg.OneToMany.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Getter
@Setter
@AllArgsConstructor
@RequiredArgsConstructor
public class Departamento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nome_departamento")
    private String nomeDepartamento;

    @Column(name = "responsavel_departamento")
    private String responsavelDepartamento;

    public Departamento(String nomeDepartamento, String responsavelDepartamento) {
        this.nomeDepartamento = nomeDepartamento;
        this.responsavelDepartamento = responsavelDepartamento;
    }

    @OneToMany(mappedBy = "departamento")
    private List<Funcionario> funcionarios;
}

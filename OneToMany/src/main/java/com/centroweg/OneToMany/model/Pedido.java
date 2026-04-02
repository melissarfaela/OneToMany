package com.centroweg.OneToMany.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Pedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private int quantidade ;

    @Column(nullable = false)
    private double preco;

    @ManyToOne
    private Cliente cliente;

    public Pedido(int quantidade, double preco, Cliente cliente) {
        this.quantidade = quantidade;
        this.preco = preco;
        this.cliente = cliente;
    }
}

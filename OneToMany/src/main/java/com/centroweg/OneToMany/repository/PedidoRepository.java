package com.centroweg.OneToMany.repository;

import com.centroweg.OneToMany.model.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PedidoRepository extends JpaRepository<Pedido, Long> {
    List<Pedido> findByClienteNomeClienteContainingIgnoreCase(String nomeCliente);

}
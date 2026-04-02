package com.centroweg.OneToMany.repository;

import com.centroweg.OneToMany.model.Produto;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProdutoRepository extends JpaRepository<Produto, Long> {

    List<Produto> findByCategoriaNomeCategoriaContainingIgnoreCase(String nomeCategoria);
    Optional<Produto> findByIdAndNomeProduto(Long id, String nomeProduto);
    Optional<Produto> findByNomeProduto(String nomeProduto);


}

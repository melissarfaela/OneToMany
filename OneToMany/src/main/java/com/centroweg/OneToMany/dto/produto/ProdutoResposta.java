package com.centroweg.OneToMany.dto.produto;

import com.centroweg.OneToMany.model.Categoria;

public record ProdutoResposta(
        Long id,
        String nomeProduto,
        double Preco,
        Long idCategoria,
        String nomeCategoria

) {
}

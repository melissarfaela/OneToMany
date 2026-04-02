package com.centroweg.OneToMany.dto.produto;

import com.centroweg.OneToMany.model.Categoria;
import jakarta.validation.constraints.NotNull;

public record ProdutoRequisicao(
        String nomeProduto,
        double preco,
        @NotNull
        Long idCategoria
) {
}

package com.centroweg.OneToMany.service;

import com.centroweg.OneToMany.dto.produto.ProdutoRequisicao;
import com.centroweg.OneToMany.dto.produto.ProdutoResposta;
import com.centroweg.OneToMany.mapper.ProdutoMapper;
import com.centroweg.OneToMany.model.Categoria;
import com.centroweg.OneToMany.model.Produto;
import com.centroweg.OneToMany.repository.CategoriaRepository;
import com.centroweg.OneToMany.repository.ProdutoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class ProdutoService {

    private final ProdutoRepository produtoRepository;
    private final ProdutoMapper produtoMapper;
    private final CategoriaRepository categoriaRepository;

    public ProdutoResposta registrarProduto(ProdutoRequisicao produtoRequisicao){
        Categoria categoria = categoriaRepository.findById(produtoRequisicao.idCategoria())
                .orElseThrow(() -> new RuntimeException("Categoria não existe!"));
        Produto produto = produtoMapper.paraEntidade(produtoRequisicao);
        produto.setCategoria(categoria);
        return produtoMapper.paraResposta(produtoRepository.save(produto));
    }

    public List<ProdutoResposta> listarTodos(){
        List<Produto> produtos = produtoRepository.findAll();
        return produtoMapper.paraListarResposta(produtos);
    }

    public ProdutoResposta buscarPorNome(String nomeProduto){
        Produto produto = produtoRepository.findByNomeProduto(nomeProduto)
                .orElseThrow(()-> new RuntimeException("Produto não existe!"));
        return produtoMapper.paraResposta(produto);
    }

    public List<ProdutoResposta> listarProdutosPorNomeCategoria(String nomeCategoria){
        List<Produto> produtos = produtoRepository.findByCategoriaNomeCategoriaContainingIgnoreCase(nomeCategoria);

        if (produtos.isEmpty()) {
            throw new RuntimeException("Não existe produtos com essa categoria!");
        }

        return produtoMapper.paraListarResposta(produtos);
    }

    public ProdutoResposta buscarPorIdNome(Long id, String nomeProduto) {
        Produto produto =  produtoRepository.findByIdAndNomeProduto(id, nomeProduto)
                .orElseThrow(() -> new RuntimeException("Produto não existe!"));
        return produtoMapper.paraResposta(produto);
    }
}

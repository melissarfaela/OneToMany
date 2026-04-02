package com.centroweg.OneToMany.service;

import com.centroweg.OneToMany.dto.categoria.CategoriaRequisicao;
import com.centroweg.OneToMany.dto.categoria.CategoriaResposta;
import com.centroweg.OneToMany.mapper.CategoriaMapper;
import com.centroweg.OneToMany.model.Categoria;
import com.centroweg.OneToMany.repository.CategoriaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class CategoriaService {

    private final CategoriaRepository categoriaRepository;
    private final CategoriaMapper categoriaMapper;

    public CategoriaResposta registrarCategoria(CategoriaRequisicao categoriaRequisicao){
        Categoria categoria = categoriaMapper.paraEntidade(categoriaRequisicao);
        return categoriaMapper.paraResposta(categoriaRepository.save(categoria));
    }

    public List<CategoriaResposta> listarTodos(){
        List<Categoria> categorias = categoriaRepository.findAll();
        return categoriaMapper.paraListarResposta(categorias);
    }

    public CategoriaResposta listarPorId(Long id){
        Categoria categoria = categoriaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Categoria não existe!"));
        return categoriaMapper.paraResposta(categoria);
    }
}

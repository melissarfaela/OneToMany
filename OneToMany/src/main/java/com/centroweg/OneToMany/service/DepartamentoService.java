package com.centroweg.OneToMany.service;

import com.centroweg.OneToMany.dto.departamento.DepartamentoRequisicao;
import com.centroweg.OneToMany.dto.departamento.DepartamentoResposta;
import com.centroweg.OneToMany.mapper.DepartamentoMapper;
import com.centroweg.OneToMany.model.Departamento;
import com.centroweg.OneToMany.repository.DepartamentoRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class DepartamentoService {

    private final DepartamentoMapper departamentoMapper;
    private final DepartamentoRepository departamentoRepository;

    public DepartamentoResposta registrarDepartamento(DepartamentoRequisicao departamentoRequisicao){
        Departamento departamento = departamentoMapper.paraEntidade(departamentoRequisicao);
        departamento = departamentoRepository.save(departamento);
        return departamentoMapper.paraResposta(departamento);
    }

    public List<DepartamentoResposta> listarTodos(){
        List<Departamento> departamentos = departamentoRepository.findAll();
        return departamentoMapper.paraListarResposta(departamentos);
    }

    public DepartamentoResposta buscarPorId(Long id){
        Departamento departamento = departamentoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Departamento não existe"));
        return departamentoMapper.paraResposta(departamento);
    }
}

package com.centroweg.OneToMany.mapper;

import com.centroweg.OneToMany.dto.departamento.DepartamentoRequisicao;
import com.centroweg.OneToMany.dto.departamento.DepartamentoResposta;
import com.centroweg.OneToMany.model.Departamento;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class DepartamentoMapper {

    public Departamento paraEntidade(DepartamentoRequisicao departamentoRequisicao){
        return new Departamento(
                departamentoRequisicao.nomeDepartamento(),
                departamentoRequisicao.responsavelDepartamento()
        );
    }

    public DepartamentoResposta paraResposta(Departamento departamento){
        return new DepartamentoResposta(
                departamento.getId(),
                departamento.getNomeDepartamento(),
                departamento.getResponsavelDepartamento()
        );
    }

    public List<DepartamentoResposta> paraListarResposta(List<Departamento> departamentos){
        List<DepartamentoResposta> lista = new ArrayList<>();
        for (Departamento departamento : departamentos){
            lista.add(paraResposta(departamento));
        }

        return lista;
    }

}

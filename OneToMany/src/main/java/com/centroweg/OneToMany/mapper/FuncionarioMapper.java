package com.centroweg.OneToMany.mapper;

import com.centroweg.OneToMany.dto.funcionario.FuncionarioRequisicao;
import com.centroweg.OneToMany.dto.funcionario.FuncionarioResposta;
import com.centroweg.OneToMany.model.Funcionario;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class FuncionarioMapper {

    public Funcionario paraEntidade(FuncionarioRequisicao funcionarioRequisicao){
        return new Funcionario(
                funcionarioRequisicao.nomeFuncionario(),
                funcionarioRequisicao.emailFuncionario()
        );
    }

    public FuncionarioResposta paraResposta(Funcionario funcionario){
        return new FuncionarioResposta(
                funcionario.getId(),
                funcionario.getNomeFuncionario(),
                funcionario.getEmailFuncionario(),
                funcionario.getDepartamento().getId()
        );
    }

    public List<FuncionarioResposta> paraListarResposta(List<Funcionario> funcionarios){
        List<FuncionarioResposta> lista = new ArrayList<>();

        for(Funcionario funcionario: funcionarios){
            lista.add(paraResposta(funcionario));
        }

        return lista;
    }
}

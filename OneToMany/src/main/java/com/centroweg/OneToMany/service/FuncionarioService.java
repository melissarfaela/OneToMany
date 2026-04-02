package com.centroweg.OneToMany.service;

import com.centroweg.OneToMany.dto.departamento.DepartamentoResposta;
import com.centroweg.OneToMany.dto.funcionario.FuncionarioRequisicao;
import com.centroweg.OneToMany.dto.funcionario.FuncionarioResposta;
import com.centroweg.OneToMany.mapper.FuncionarioMapper;
import com.centroweg.OneToMany.model.Departamento;
import com.centroweg.OneToMany.model.Funcionario;
import com.centroweg.OneToMany.repository.DepartamentoRepository;
import com.centroweg.OneToMany.repository.FuncionarioRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@AllArgsConstructor
@Service
public class FuncionarioService {

    private final DepartamentoRepository departamentoRepository;
    private final FuncionarioMapper funcionarioMapper;
    private final FuncionarioRepository funcionarioRepository;

    public FuncionarioResposta registrarFuncionario(FuncionarioRequisicao funcionarioRequisicao){
        Departamento departamento = departamentoRepository.findById(funcionarioRequisicao.departamentoId())
                .orElseThrow(() -> new RuntimeException("Departamento não existe."));
        Funcionario funcionario = funcionarioMapper.paraEntidade(funcionarioRequisicao);
        funcionario.setDepartamento(departamento);

        return funcionarioMapper.paraResposta(funcionarioRepository.save(funcionario));
    }

    public List<FuncionarioResposta> listarTodos(){
        List<Funcionario> funcionarios = funcionarioRepository.findAll();
        return funcionarioMapper.paraListarResposta(funcionarios);
    }

    public FuncionarioResposta buscarPorId(Long id){
        Funcionario funcionario = funcionarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Funcionario não existe"));
        return funcionarioMapper.paraResposta(funcionario);
    }

    public FuncionarioResposta buscarPorNome(String nomeFuncionario){
        Funcionario funcionario = funcionarioRepository.findBynomeFuncionario(nomeFuncionario)
                .orElseThrow(() -> new RuntimeException("Funcionário não existe!"));
        return funcionarioMapper.paraResposta(funcionario);
    }

    public List<FuncionarioResposta> buscarPorDepartamento(Long departamentoId){
        List<Funcionario> funcionarios = funcionarioRepository.findByDepartamentoId(departamentoId);

        if (funcionarios.isEmpty()){
            throw new RuntimeException("Departamento não existe!");
        }

        return funcionarioMapper.paraListarResposta(funcionarios);
    }


}

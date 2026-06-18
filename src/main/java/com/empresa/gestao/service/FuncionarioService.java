package com.empresa.gestao.service;

import com.empresa.gestao.model.Funcionario;
import com.empresa.gestao.repository.FuncionarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class FuncionarioService {

    @Autowired
    private FuncionarioRepository repository;

    public List<Funcionario> listarTodos() {
        return repository.findAll();
    }

    public Funcionario buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Funcionário não encontrado"));
    }

    public Funcionario salvar(Funcionario funcionario) {
        return repository.save(funcionario);
    }

    public Funcionario atualizar(Long id, Funcionario dados) {
        Funcionario f = buscarPorId(id);
        f.setNome(dados.getNome());
        f.setCpf(dados.getCpf());
        f.setCargo(dados.getCargo());
        f.setSalario(dados.getSalario());
        f.setEmail(dados.getEmail());
        f.setTelefone(dados.getTelefone());
        return repository.save(f);
    }

    public void deletar(Long id) {
        repository.deleteById(id);
    }
}
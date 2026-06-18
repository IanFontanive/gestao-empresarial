package com.empresa.gestao.service;

import com.empresa.gestao.model.Produto;
import com.empresa.gestao.repository.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProdutoService {

    @Autowired
    private ProdutoRepository repository;

    public List<Produto> listarTodos() {
        return repository.findAll();
    }

    public Produto buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produto não encontrado"));
    }

    public Produto salvar(Produto produto) {
        return repository.save(produto);
    }

    public Produto atualizar(Long id, Produto dados) {
        Produto p = buscarPorId(id);
        p.setNome(dados.getNome());
        p.setDescricao(dados.getDescricao());
        p.setPreco(dados.getPreco());
        p.setQuantidadeEstoque(dados.getQuantidadeEstoque());
        p.setEstoqueMinimo(dados.getEstoqueMinimo());
        return repository.save(p);
    }

    public void deletar(Long id) {
        repository.deleteById(id);
    }
}
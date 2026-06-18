package com.empresa.gestao.service;

import com.empresa.gestao.model.Produto;
import com.empresa.gestao.model.Venda;
import com.empresa.gestao.repository.ProdutoRepository;
import com.empresa.gestao.repository.VendaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class RelatorioService {

    @Autowired
    private VendaRepository vendaRepository;

    @Autowired
    private ProdutoRepository produtoRepository;

    public List<Venda> relatorioVendas() {
        return vendaRepository.findAll();
    }

    public List<Produto> relatorioEstoque() {
        return produtoRepository.findAll();
    }

    public List<Produto> relatorioFaltas() {
        return produtoRepository.findAll()
                .stream()
                .filter(p -> p.getQuantidadeEstoque() <= p.getEstoqueMinimo())
                .collect(Collectors.toList());
    }
}
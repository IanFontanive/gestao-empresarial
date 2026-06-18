package com.empresa.gestao.controller;

import com.empresa.gestao.model.Produto;
import com.empresa.gestao.model.Venda;
import com.empresa.gestao.service.RelatorioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/relatorios")
public class RelatorioController {

    @Autowired
    private RelatorioService service;

    @GetMapping("/vendas")
    public List<Venda> vendas() {
        return service.relatorioVendas();
    }

    @GetMapping("/estoque")
    public List<Produto> estoque() {
        return service.relatorioEstoque();
    }

    @GetMapping("/faltas")
    public List<Produto> faltas() {
        return service.relatorioFaltas();
    }
}
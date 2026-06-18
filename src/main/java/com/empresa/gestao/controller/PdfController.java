package com.empresa.gestao.controller;

import com.empresa.gestao.model.Funcionario;
import com.empresa.gestao.model.Venda;
import com.empresa.gestao.service.FuncionarioService;
import com.empresa.gestao.service.PdfService;
import com.empresa.gestao.service.VendaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/pdf")
public class PdfController {

    @Autowired
    private PdfService pdfService;

    @Autowired
    private FuncionarioService funcionarioService;

    @Autowired
    private VendaService vendaService;

    @GetMapping("/folha-pagamento")
    public ResponseEntity<byte[]> folhaPagamento() throws Exception {
        List<Funcionario> funcionarios = funcionarioService.listarTodos();
        byte[] pdf = pdfService.gerarFolhaPagamento(funcionarios);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_PDF);
        headers.setContentDispositionFormData("attachment", "folha-pagamento.pdf");

        return ResponseEntity.ok().headers(headers).body(pdf);
    }

    @GetMapping("/nota-fiscal/{vendaId}")
    public ResponseEntity<byte[]> notaFiscal(@PathVariable Long vendaId) throws Exception {
        Venda venda = vendaService.buscarPorId(vendaId);
        byte[] pdf = pdfService.gerarNotaFiscal(venda);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_PDF);
        headers.setContentDispositionFormData("attachment", "nota-fiscal.pdf");

        return ResponseEntity.ok().headers(headers).body(pdf);
    }
}
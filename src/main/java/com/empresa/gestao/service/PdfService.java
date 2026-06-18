package com.empresa.gestao.service;

import com.empresa.gestao.model.Funcionario;
import com.empresa.gestao.model.Venda;
import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;
import org.springframework.stereotype.Service;
import java.io.ByteArrayOutputStream;
import java.util.List;

@Service
public class PdfService {

    public byte[] gerarFolhaPagamento(List<Funcionario> funcionarios) throws Exception {
        Document document = new Document();
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        PdfWriter.getInstance(document, out);
        document.open();

        Font titulo = new Font(Font.FontFamily.HELVETICA, 16, Font.BOLD);
        Font cabecalho = new Font(Font.FontFamily.HELVETICA, 11, Font.BOLD);
        Font normal = new Font(Font.FontFamily.HELVETICA, 10);

        document.add(new Paragraph("FOLHA DE PAGAMENTO", titulo));
        document.add(new Paragraph(" "));

        PdfPTable tabela = new PdfPTable(4);
        tabela.setWidthPercentage(100);

        tabela.addCell(new Phrase("Nome", cabecalho));
        tabela.addCell(new Phrase("CPF", cabecalho));
        tabela.addCell(new Phrase("Cargo", cabecalho));
        tabela.addCell(new Phrase("Salário", cabecalho));

        for (Funcionario f : funcionarios) {
            tabela.addCell(new Phrase(f.getNome(), normal));
            tabela.addCell(new Phrase(f.getCpf(), normal));
            tabela.addCell(new Phrase(f.getCargo(), normal));
            tabela.addCell(new Phrase("R$ " + f.getSalario().toString(), normal));
        }

        document.add(tabela);
        document.close();
        return out.toByteArray();
    }

    public byte[] gerarNotaFiscal(Venda venda) throws Exception {
        Document document = new Document();
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        PdfWriter.getInstance(document, out);
        document.open();

        Font titulo = new Font(Font.FontFamily.HELVETICA, 16, Font.BOLD);
        Font cabecalho = new Font(Font.FontFamily.HELVETICA, 11, Font.BOLD);
        Font normal = new Font(Font.FontFamily.HELVETICA, 10);

        document.add(new Paragraph("NOTA FISCAL", titulo));
        document.add(new Paragraph(" "));
        document.add(new Paragraph("Venda ID: " + venda.getId(), normal));
        document.add(new Paragraph("Cliente: " + venda.getCliente().getNome(), normal));
        document.add(new Paragraph("Funcionário: " + venda.getFuncionario().getNome(), normal));
        document.add(new Paragraph("Data: " + venda.getDataVenda().toString(), normal));
        document.add(new Paragraph(" "));

        PdfPTable tabela = new PdfPTable(4);
        tabela.setWidthPercentage(100);

        tabela.addCell(new Phrase("Produto", cabecalho));
        tabela.addCell(new Phrase("Qtd", cabecalho));
        tabela.addCell(new Phrase("Preço Unit.", cabecalho));
        tabela.addCell(new Phrase("Subtotal", cabecalho));

        venda.getItens().forEach(item -> {
            tabela.addCell(new Phrase(item.getProduto().getNome(), normal));
            tabela.addCell(new Phrase(item.getQuantidade().toString(), normal));
            tabela.addCell(new Phrase("R$ " + item.getPrecoUnitario().toString(), normal));
            tabela.addCell(new Phrase("R$ " + item.getSubtotal().toString(), normal));
        });

        document.add(tabela);
        document.add(new Paragraph(" "));
        document.add(new Paragraph("TOTAL: R$ " + venda.getTotal().toString(), cabecalho));

        document.close();
        return out.toByteArray();
    }
}
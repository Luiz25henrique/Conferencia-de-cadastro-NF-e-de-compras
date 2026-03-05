package br.com.dmob.gr.conferencia.de.nfe.entrada.service;

import br.com.dmob.gr.conferencia.de.nfe.entrada.model.NotaFiscal;
import com.lowagie.text.*;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import org.springframework.stereotype.Service;

import java.awt.Color;
import java.io.ByteArrayOutputStream;

@Service
public class PdfService {

    public byte[] gerarRelatorio(NotaFiscal nota) {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        Document document = new Document(PageSize.A4, 30, 30, 30, 30);

        try {
            PdfWriter.getInstance(document, out);
            document.open();

            // Título Principal
            Font fontTitulo = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 14);
            Paragraph titulo = new Paragraph("CONFERÊNCIA NOTAS FISCAIS", fontTitulo);
            titulo.setAlignment(Element.ALIGN_CENTER);
            document.add(titulo);

            Paragraph subTitulo = new Paragraph("Nº NOTA: " + nota.getNumeroNfe(), fontTitulo);
            subTitulo.setAlignment(Element.ALIGN_CENTER);
            document.add(subTitulo);
            document.add(new Paragraph(" "));

            // --- MUDANÇA 1: TABELAS COM APENAS 2 COLUNAS (Removido "Valor em Real" e "Data") ---

            // Custo de Aquisição
            PdfPTable tabelaCusto = criarTabelaPadrao(2, "CUSTO DE AQUISIÇÃO DA MERCADORIA");
            tabelaCusto.addCell("Detalhamento");
            tabelaCusto.addCell("Valor em porcentagem");

            adicionarLinhaSimples(tabelaCusto, "ICMS de Compra:", nota.getIcmsDeCompra());
            adicionarLinhaSimples(tabelaCusto, "IPI:", nota.getIpi());
            adicionarLinhaSimples(tabelaCusto, "Frete:", nota.getFrete());
            adicionarLinhaSimples(tabelaCusto, "Imp. Federais:", nota.getImpostoFederais()); // NOVO
            adicionarLinhaSimples(tabelaCusto, "Comissão:", nota.getComissao()); // NOVO
            adicionarLinhaSimples(tabelaCusto, "Margem de Lucro:", nota.getMargemDeLucro());
            document.add(tabelaCusto);
            document.add(new Paragraph(" "));

            // --- MUDANÇA 2: DADOS DE LANÇAMENTOS NA SEGUNDA COLUNA ---
            PdfPTable tabelaLancamento = criarTabelaPadrao(2, "DADOS DE LANÇAMENTOS");

            // Agora os dados entram logo após o label, preenchendo a 2ª coluna
            adicionarLinhaSimples(tabelaLancamento, "Boletos Provisionados:", nota.isBoletosEmitidos() ? "SIM" : "NÃO");
            adicionarLinhaSimples(tabelaLancamento, "Boletos no financeiro:", nota.isBoletosNoFinanceiro() ? "SIM" : "NÃO");
            adicionarLinhaSimples(tabelaLancamento, "Meia NF-e:", nota.isMeiaNfe() ? "SIM" : "NÃO"); // NOVO
            adicionarLinhaSimples(tabelaLancamento, "Lançado Fiscal:", "N° " + nota.getCodLancamentoFiscal());
            adicionarLinhaSimples(tabelaLancamento, "Lançado Gerencial:", "N° " + nota.getCodLancamentoGerencial());
            adicionarLinhaSimples(tabelaLancamento, "Pedido Anexado:", "N° " + nota.getPedidoAnexado());

            // Observação ocupando as 2 colunas
            PdfPCell cellObs = new PdfPCell(new Phrase("Observação: " + nota.getObservacao()));
            cellObs.setColspan(2);
            cellObs.setMinimumHeight(40);
            tabelaLancamento.addCell(cellObs);

            document.add(tabelaLancamento);

            // Rodapé de Assinaturas
            document.add(new Paragraph(" "));
            PdfPTable assinaturas = new PdfPTable(2);
            assinaturas.setWidthPercentage(100);
            assinaturas.addCell(criarCellAssinatura("RESPONSÁVEL PELO LANÇAMENTO"));
            assinaturas.addCell(criarCellAssinatura("RESPONSÁVEL PELA CONFERÊNCIA"));
            document.add(assinaturas);

            document.close();
        } catch (Exception e) { e.printStackTrace(); }
        return out.toByteArray();
    }

    private PdfPTable criarTabelaPadrao(int colunas, String titulo) {
        PdfPTable table = new PdfPTable(colunas);
        table.setWidthPercentage(100);
        // Define larguras proporcionais (ex: 70% para texto, 30% para valores)
        try {
            table.setWidths(new float[]{7f, 3f});
        } catch (Exception e) {}

        PdfPCell header = new PdfPCell(new Phrase(titulo, FontFactory.getFont(FontFactory.HELVETICA_BOLD)));
        header.setColspan(colunas);
        header.setBackgroundColor(Color.LIGHT_GRAY);
        header.setHorizontalAlignment(Element.ALIGN_CENTER);
        table.addCell(header);
        return table;
    }

    // Novo método simplificado para adicionar apenas 2 células por linha
    private void adicionarLinhaSimples(PdfPTable table, String label, String valor) {
        table.addCell(label);
        table.addCell(valor != null ? valor : "");
    }

    private PdfPCell criarCellAssinatura(String texto) {
        PdfPCell cell = new PdfPCell(new Phrase("\n\n__________________________\n" + texto));
        cell.setBorder(Rectangle.NO_BORDER);
        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
        return cell;
    }
}
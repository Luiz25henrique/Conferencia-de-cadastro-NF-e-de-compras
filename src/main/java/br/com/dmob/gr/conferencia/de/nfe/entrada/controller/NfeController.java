package br.com.dmob.gr.conferencia.de.nfe.entrada.controller;

import br.com.dmob.gr.conferencia.de.nfe.entrada.model.NotaFiscal;
import br.com.dmob.gr.conferencia.de.nfe.entrada.service.PdfService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class NfeController {

    @Autowired // Adicione isso no topo da classe para o Spring injetar o serviço
    private PdfService pdfService;

    @PostMapping("/gerar")
    public ResponseEntity<byte[]> processarFormulario(NotaFiscal nota) {
        // Chama o serviço para criar o PDF em memória
        byte[] pdfBytes = pdfService.gerarRelatorio(nota);

        // Configura os cabeçalhos para o navegador entender que é um download de arquivo
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_PDF);
        headers.setContentDispositionFormData("attachment", "Relatorio_NFe_" + nota.getNumeroNfe() + ".pdf");

        return new ResponseEntity<>(pdfBytes, headers, HttpStatus.OK);
    }

    // Rota para abrir o formulário vazio
    @GetMapping("/")
    public String exibirFormulario(Model model) {
        model.addAttribute("nota", new NotaFiscal());
        return "formulario"; // Procura o arquivo formulario.html em src/main/resources/templates
    }




}

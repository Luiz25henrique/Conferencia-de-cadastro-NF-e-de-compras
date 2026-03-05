package br.com.dmob.gr.conferencia.de.nfe.entrada.model;

import lombok.Data;

@Data // O Lombok cria os Getters, Setters e o ToString sozinho
public class NotaFiscal {
    private String numeroNfe;
    private Estabelecimento estabelecimento; // Usando o Enum
    private String fornecedor;

    // Financeiro/Impostos (String para preenchimento livre)
    private String icmsDeCompra;
    private String ipi;
    private String frete;
    private String impostoFederais;
    private String comissao;
    private String despesasFixas;
    private String despesasVariaveis;
    private String margemDeLucro;

    // Conferência (Boolean para Checkbox)
    private boolean boletosEmitidos;
    private boolean boletosNoFinanceiro;
    private boolean guiaFrete;
    private boolean meiaNfe;
    private String pedidoAnexado;

    // Códigos e Observação
    private String codLancamentoFiscal;
    private String codLancamentoGerencial;
    private String observacao;
}

package br.com.dmob.gr.conferencia.de.nfe.entrada.model;

public enum Estabelecimento {
    JDN("Juazeiro do Norte - CE"),
    PB("Patos - PB");

    private String nomeExibicao;
    Estabelecimento(String nome) { this.nomeExibicao = nome; }
    public String getNomeExibicao() { return nomeExibicao; }
}

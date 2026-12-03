package br.com.recycletech.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/** Tipo de material recebido (papel, plástico, eletrônico...). */
public class Material {

    private Integer id;
    private String codigo;
    private String nome;
    private String categoria;
    private String unidadeMedida;
    private String descricao;
    private boolean perigoso;
    private String instrucoesDescarte;
    private BigDecimal valorReferenciaKg;
    private boolean ativo = true;
    private LocalDateTime dataCriacao;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public String getUnidadeMedida() {
        return unidadeMedida;
    }

    public void setUnidadeMedida(String unidadeMedida) {
        this.unidadeMedida = unidadeMedida;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public boolean isPerigoso() {
        return perigoso;
    }

    public void setPerigoso(boolean perigoso) {
        this.perigoso = perigoso;
    }

    public String getInstrucoesDescarte() {
        return instrucoesDescarte;
    }

    public void setInstrucoesDescarte(String instrucoesDescarte) {
        this.instrucoesDescarte = instrucoesDescarte;
    }

    public BigDecimal getValorReferenciaKg() {
        return valorReferenciaKg;
    }

    public void setValorReferenciaKg(BigDecimal valorReferenciaKg) {
        this.valorReferenciaKg = valorReferenciaKg;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }

    public LocalDateTime getDataCriacao() {
        return dataCriacao;
    }

    public void setDataCriacao(LocalDateTime dataCriacao) {
        this.dataCriacao = dataCriacao;
    }
}

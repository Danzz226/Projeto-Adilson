package br.com.recycletech.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/** Material aceito por um ponto de coleta (PontoColeta x Material). */
public class PontoMaterial {

    private Integer id;
    private Integer pontoColetaId;
    private Integer materialId;
    private BigDecimal capacidadeMaxima;
    private BigDecimal quantidadeAtual;
    private LocalDate aceitaDesde;
    private String observacao;
    private boolean ativo = true;
    private LocalDateTime dataCriacao;
    private LocalDateTime dataAtualizacao;
    private String pontoNome; // exibição (JOIN)
    private String materialNome; // exibição (JOIN)
    private String unidadeMedida; // exibição (JOIN)

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getPontoColetaId() {
        return pontoColetaId;
    }

    public void setPontoColetaId(Integer pontoColetaId) {
        this.pontoColetaId = pontoColetaId;
    }

    public Integer getMaterialId() {
        return materialId;
    }

    public void setMaterialId(Integer materialId) {
        this.materialId = materialId;
    }

    public BigDecimal getCapacidadeMaxima() {
        return capacidadeMaxima;
    }

    public void setCapacidadeMaxima(BigDecimal capacidadeMaxima) {
        this.capacidadeMaxima = capacidadeMaxima;
    }

    public BigDecimal getQuantidadeAtual() {
        return quantidadeAtual;
    }

    public void setQuantidadeAtual(BigDecimal quantidadeAtual) {
        this.quantidadeAtual = quantidadeAtual;
    }

    public LocalDate getAceitaDesde() {
        return aceitaDesde;
    }

    public void setAceitaDesde(LocalDate aceitaDesde) {
        this.aceitaDesde = aceitaDesde;
    }

    public String getObservacao() {
        return observacao;
    }

    public void setObservacao(String observacao) {
        this.observacao = observacao;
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

    public LocalDateTime getDataAtualizacao() {
        return dataAtualizacao;
    }

    public void setDataAtualizacao(LocalDateTime dataAtualizacao) {
        this.dataAtualizacao = dataAtualizacao;
    }

    public String getPontoNome() {
        return pontoNome;
    }

    public void setPontoNome(String pontoNome) {
        this.pontoNome = pontoNome;
    }

    public String getMaterialNome() {
        return materialNome;
    }

    public void setMaterialNome(String materialNome) {
        this.materialNome = materialNome;
    }

    public String getUnidadeMedida() {
        return unidadeMedida;
    }

    public void setUnidadeMedida(String unidadeMedida) {
        this.unidadeMedida = unidadeMedida;
    }
}

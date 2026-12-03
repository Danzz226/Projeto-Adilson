package br.com.recycletech.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/** Material recolhido em uma coleta (Coleta x Material x peso). */
public class ItemColeta {

    private Integer id;
    private Integer coletaId;
    private Integer materialId;
    private BigDecimal pesoKg;
    private Integer quantidade;
    private String condicao;
    private String destino;
    private BigDecimal valorEstimado;
    private String observacao;
    private LocalDateTime dataCriacao;
    private String materialNome; // exibição (JOIN)
    private String materialCategoria; // exibição (JOIN)

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getColetaId() {
        return coletaId;
    }

    public void setColetaId(Integer coletaId) {
        this.coletaId = coletaId;
    }

    public Integer getMaterialId() {
        return materialId;
    }

    public void setMaterialId(Integer materialId) {
        this.materialId = materialId;
    }

    public BigDecimal getPesoKg() {
        return pesoKg;
    }

    public void setPesoKg(BigDecimal pesoKg) {
        this.pesoKg = pesoKg;
    }

    public Integer getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(Integer quantidade) {
        this.quantidade = quantidade;
    }

    public String getCondicao() {
        return condicao;
    }

    public void setCondicao(String condicao) {
        this.condicao = condicao;
    }

    public String getDestino() {
        return destino;
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }

    public BigDecimal getValorEstimado() {
        return valorEstimado;
    }

    public void setValorEstimado(BigDecimal valorEstimado) {
        this.valorEstimado = valorEstimado;
    }

    public String getObservacao() {
        return observacao;
    }

    public void setObservacao(String observacao) {
        this.observacao = observacao;
    }

    public LocalDateTime getDataCriacao() {
        return dataCriacao;
    }

    public void setDataCriacao(LocalDateTime dataCriacao) {
        this.dataCriacao = dataCriacao;
    }

    public String getMaterialNome() {
        return materialNome;
    }

    public void setMaterialNome(String materialNome) {
        this.materialNome = materialNome;
    }

    public String getMaterialCategoria() {
        return materialCategoria;
    }

    public void setMaterialCategoria(String materialCategoria) {
        this.materialCategoria = materialCategoria;
    }
}

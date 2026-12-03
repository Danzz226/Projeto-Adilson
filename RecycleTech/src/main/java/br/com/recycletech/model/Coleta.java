package br.com.recycletech.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

/** Registro de coleta realizada; gera o certificado de descarte. */
public class Coleta {

    private Integer id;
    private Integer agendamentoId;
    private Integer rotaId;
    private Integer funcionarioId;
    private LocalDate dataColeta;
    private LocalTime horaInicio;
    private LocalTime horaFim;
    private BigDecimal pesoTotalKg;
    private String observacao;
    private String codigoCertificado;
    private LocalDateTime certificadoEmitidoEm;
    private LocalDateTime dataCriacao;
    private String funcionarioNome; // exibição (JOIN)
    private String rotaNome; // exibição (JOIN)
    private String codigoRastreio; // exibição (JOIN)
    private String solicitanteNome; // exibição (JOIN)
    private String solicitanteDocumento; // exibição (JOIN)
    private List<ItemColeta> itens = new ArrayList<>(); // itens carregados à parte

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getAgendamentoId() {
        return agendamentoId;
    }

    public void setAgendamentoId(Integer agendamentoId) {
        this.agendamentoId = agendamentoId;
    }

    public Integer getRotaId() {
        return rotaId;
    }

    public void setRotaId(Integer rotaId) {
        this.rotaId = rotaId;
    }

    public Integer getFuncionarioId() {
        return funcionarioId;
    }

    public void setFuncionarioId(Integer funcionarioId) {
        this.funcionarioId = funcionarioId;
    }

    public LocalDate getDataColeta() {
        return dataColeta;
    }

    public void setDataColeta(LocalDate dataColeta) {
        this.dataColeta = dataColeta;
    }

    public LocalTime getHoraInicio() {
        return horaInicio;
    }

    public void setHoraInicio(LocalTime horaInicio) {
        this.horaInicio = horaInicio;
    }

    public LocalTime getHoraFim() {
        return horaFim;
    }

    public void setHoraFim(LocalTime horaFim) {
        this.horaFim = horaFim;
    }

    public BigDecimal getPesoTotalKg() {
        return pesoTotalKg;
    }

    public void setPesoTotalKg(BigDecimal pesoTotalKg) {
        this.pesoTotalKg = pesoTotalKg;
    }

    public String getObservacao() {
        return observacao;
    }

    public void setObservacao(String observacao) {
        this.observacao = observacao;
    }

    public String getCodigoCertificado() {
        return codigoCertificado;
    }

    public void setCodigoCertificado(String codigoCertificado) {
        this.codigoCertificado = codigoCertificado;
    }

    public LocalDateTime getCertificadoEmitidoEm() {
        return certificadoEmitidoEm;
    }

    public void setCertificadoEmitidoEm(LocalDateTime certificadoEmitidoEm) {
        this.certificadoEmitidoEm = certificadoEmitidoEm;
    }

    public LocalDateTime getDataCriacao() {
        return dataCriacao;
    }

    public void setDataCriacao(LocalDateTime dataCriacao) {
        this.dataCriacao = dataCriacao;
    }

    public String getFuncionarioNome() {
        return funcionarioNome;
    }

    public void setFuncionarioNome(String funcionarioNome) {
        this.funcionarioNome = funcionarioNome;
    }

    public String getRotaNome() {
        return rotaNome;
    }

    public void setRotaNome(String rotaNome) {
        this.rotaNome = rotaNome;
    }

    public String getCodigoRastreio() {
        return codigoRastreio;
    }

    public void setCodigoRastreio(String codigoRastreio) {
        this.codigoRastreio = codigoRastreio;
    }

    public String getSolicitanteNome() {
        return solicitanteNome;
    }

    public void setSolicitanteNome(String solicitanteNome) {
        this.solicitanteNome = solicitanteNome;
    }

    public String getSolicitanteDocumento() {
        return solicitanteDocumento;
    }

    public void setSolicitanteDocumento(String solicitanteDocumento) {
        this.solicitanteDocumento = solicitanteDocumento;
    }

    public List<ItemColeta> getItens() {
        return itens;
    }

    public void setItens(List<ItemColeta> itens) {
        this.itens = itens;
    }
}

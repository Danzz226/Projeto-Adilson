package br.com.recycletech.dao;

import br.com.recycletech.model.Coleta;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;

public class ColetaDAO extends BaseDAO {

    private static final String SELECT
            = "SELECT c.*, f.nome AS funcionario_nome, r.nome AS rota_nome, a.codigo_rastreio, "
            + "s.nome AS solicitante_nome, s.cpf_cnpj AS solicitante_documento FROM coleta c "
            + "JOIN funcionario f ON f.id = c.funcionario_id LEFT JOIN rota r ON r.id = c.rota_id "
            + "LEFT JOIN agendamento a ON a.id = c.agendamento_id LEFT JOIN solicitante s ON s.id = a.solicitante_id ";

    public ColetaDAO() {
    }

    public ColetaDAO(Connection c) {
        super(c);
    }

    private static Coleta map(ResultSet rs) throws SQLException {
        Coleta c = new Coleta();
        c.setId(rs.getInt("id"));
        c.setAgendamentoId(getInt(rs, "agendamento_id"));
        c.setRotaId(getInt(rs, "rota_id"));
        c.setFuncionarioId(rs.getInt("funcionario_id"));
        c.setDataColeta(getDate(rs, "data_coleta"));
        c.setHoraInicio(getTime(rs, "hora_inicio"));
        c.setHoraFim(getTime(rs, "hora_fim"));
        c.setPesoTotalKg(getDec(rs, "peso_total_kg"));
        c.setObservacao(rs.getString("observacao"));
        c.setCodigoCertificado(rs.getString("codigo_certificado"));
        c.setCertificadoEmitidoEm(getDateTime(rs, "certificado_emitido_em"));
        c.setDataCriacao(getDateTime(rs, "data_criacao"));
        c.setFuncionarioNome(rs.getString("funcionario_nome"));
        c.setRotaNome(rs.getString("rota_nome"));
        c.setCodigoRastreio(rs.getString("codigo_rastreio"));
        c.setSolicitanteNome(rs.getString("solicitante_nome"));
        c.setSolicitanteDocumento(rs.getString("solicitante_documento"));
        return c;
    }

    public List<Coleta> listar() {
        return query(SELECT + "ORDER BY c.data_coleta DESC, c.id DESC", ColetaDAO::map);
    }

    public Coleta buscarPorId(int id) {
        return queryOne(SELECT + "WHERE c.id = ?", ColetaDAO::map, id);
    }

    public Coleta buscarPorAgendamento(int agendamentoId) {
        return queryOne(SELECT + "WHERE c.agendamento_id = ?", ColetaDAO::map, agendamentoId);
    }

    /** Certificados emitidos para um solicitante ("Meus certificados"). */
    public List<Coleta> listarCertificadosPorSolicitante(int solicitanteId) {
        return query(SELECT + "WHERE a.solicitante_id = ? AND c.codigo_certificado IS NOT NULL "
                + "ORDER BY c.certificado_emitido_em DESC", ColetaDAO::map, solicitanteId);
    }

    public Coleta buscarPorCertificado(String codigo) {
        return queryOne(SELECT + "WHERE c.codigo_certificado = ?", ColetaDAO::map, codigo);
    }

    public int inserir(Coleta c) {
        int id = insert("INSERT INTO coleta (agendamento_id, rota_id, funcionario_id, data_coleta, hora_inicio, hora_fim, "
                + "peso_total_kg, observacao) VALUES (?,?,?,?,?,?,?,?)",
                c.getAgendamentoId(), c.getRotaId(), c.getFuncionarioId(), c.getDataColeta(), c.getHoraInicio(),
                c.getHoraFim(), c.getPesoTotalKg() == null ? java.math.BigDecimal.ZERO : c.getPesoTotalKg(),
                c.getObservacao());
        c.setId(id);
        return id;
    }

    public void atualizar(Coleta c) {
        update("UPDATE coleta SET agendamento_id=?, rota_id=?, funcionario_id=?, data_coleta=?, hora_inicio=?, hora_fim=?, "
                + "observacao=? WHERE id=?",
                c.getAgendamentoId(), c.getRotaId(), c.getFuncionarioId(), c.getDataColeta(), c.getHoraInicio(),
                c.getHoraFim(), c.getObservacao(), c.getId());
    }

    /** Recalcula o peso total a partir dos itens. */
    public void recalcularPeso(int coletaId) {
        update("UPDATE coleta SET peso_total_kg = (SELECT COALESCE(SUM(peso_kg),0) FROM item_coleta WHERE coleta_id = ?) "
                + "WHERE id = ?", coletaId, coletaId);
    }

    public void emitirCertificado(int coletaId, String codigo) {
        update("UPDATE coleta SET codigo_certificado=?, certificado_emitido_em=? WHERE id=? AND codigo_certificado IS NULL",
                codigo, LocalDateTime.now(), coletaId);
    }

    public void excluir(int id) {
        update("DELETE FROM coleta WHERE id=?", id);
    }
}

package br.com.recycletech.dao;

import br.com.recycletech.model.Agendamento;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class AgendamentoDAO extends BaseDAO {

    private static final String SELECT
            = "SELECT a.*, s.nome AS solicitante_nome, r.nome AS rota_nome, b.nome AS bairro_nome FROM agendamento a "
            + "JOIN solicitante s ON s.id = a.solicitante_id LEFT JOIN rota r ON r.id = a.rota_id "
            + "LEFT JOIN bairro b ON b.id = a.bairro_id ";

    public AgendamentoDAO() {
    }

    public AgendamentoDAO(Connection c) {
        super(c);
    }

    private static Agendamento map(ResultSet rs) throws SQLException {
        Agendamento a = new Agendamento();
        a.setId(rs.getInt("id"));
        a.setCodigoRastreio(rs.getString("codigo_rastreio"));
        a.setSolicitanteId(rs.getInt("solicitante_id"));
        a.setRotaId(getInt(rs, "rota_id"));
        a.setDataSolicitacao(getDateTime(rs, "data_solicitacao"));
        a.setDataAgendada(getDate(rs, "data_agendada"));
        a.setTurnoPreferido(rs.getString("turno_preferido"));
        a.setCep(rs.getString("cep"));
        a.setLogradouro(rs.getString("logradouro"));
        a.setNumero(rs.getString("numero"));
        a.setBairroId(getInt(rs, "bairro_id"));
        a.setDescricaoItens(rs.getString("descricao_itens"));
        a.setPesoEstimadoKg(getDec(rs, "peso_estimado_kg"));
        a.setStatus(rs.getString("status"));
        a.setObservacao(rs.getString("observacao"));
        a.setDataAtualizacao(getDateTime(rs, "data_atualizacao"));
        a.setSolicitanteNome(rs.getString("solicitante_nome"));
        a.setRotaNome(rs.getString("rota_nome"));
        a.setBairroNome(rs.getString("bairro_nome"));
        return a;
    }

    public List<Agendamento> listar() {
        return query(SELECT + "ORDER BY a.data_agendada DESC, a.id DESC", AgendamentoDAO::map);
    }

    public List<Agendamento> listarPorStatus(String status) {
        return query(SELECT + "WHERE a.status = ? ORDER BY a.data_agendada", AgendamentoDAO::map, status);
    }

    public List<Agendamento> listarPorSolicitante(int solicitanteId) {
        return query(SELECT + "WHERE a.solicitante_id = ? ORDER BY a.data_solicitacao DESC",
                AgendamentoDAO::map, solicitanteId);
    }

    /** Agendamentos ainda sem coleta registrada (para o formulário de coleta). */
    public List<Agendamento> listarSemColeta() {
        return query(SELECT + "WHERE a.status IN ('pendente','agendado') "
                + "AND NOT EXISTS (SELECT 1 FROM coleta c WHERE c.agendamento_id = a.id) ORDER BY a.data_agendada",
                AgendamentoDAO::map);
    }

    public Agendamento buscarPorId(int id) {
        return queryOne(SELECT + "WHERE a.id = ?", AgendamentoDAO::map, id);
    }

    public Agendamento buscarPorCodigo(String codigo) {
        return queryOne(SELECT + "WHERE a.codigo_rastreio = ?", AgendamentoDAO::map, codigo);
    }

    public int inserir(Agendamento a) {
        int id = insert("INSERT INTO agendamento (codigo_rastreio, solicitante_id, rota_id, data_agendada, turno_preferido, "
                + "cep, logradouro, numero, bairro_id, descricao_itens, peso_estimado_kg, status, observacao) "
                + "VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?)",
                a.getCodigoRastreio(), a.getSolicitanteId(), a.getRotaId(), a.getDataAgendada(), a.getTurnoPreferido(),
                a.getCep(), a.getLogradouro(), a.getNumero(), a.getBairroId(), a.getDescricaoItens(),
                a.getPesoEstimadoKg(), a.getStatus(), a.getObservacao());
        a.setId(id);
        return id;
    }

    public void atualizar(Agendamento a) {
        update("UPDATE agendamento SET solicitante_id=?, rota_id=?, data_agendada=?, turno_preferido=?, cep=?, logradouro=?, "
                + "numero=?, bairro_id=?, descricao_itens=?, peso_estimado_kg=?, status=?, observacao=? WHERE id=?",
                a.getSolicitanteId(), a.getRotaId(), a.getDataAgendada(), a.getTurnoPreferido(), a.getCep(),
                a.getLogradouro(), a.getNumero(), a.getBairroId(), a.getDescricaoItens(), a.getPesoEstimadoKg(),
                a.getStatus(), a.getObservacao(), a.getId());
    }

    public void alterarStatus(int id, String status) {
        update("UPDATE agendamento SET status=? WHERE id=?", status, id);
    }

    /** Cancela apenas se pertencer ao solicitante e ainda não estiver concluído. */
    public boolean cancelarDoSolicitante(int id, int solicitanteId) {
        return update("UPDATE agendamento SET status='cancelado' WHERE id=? AND solicitante_id=? "
                + "AND status IN ('pendente','agendado')", id, solicitanteId) > 0;
    }

    public void excluir(int id) {
        update("DELETE FROM agendamento WHERE id=?", id);
    }
}

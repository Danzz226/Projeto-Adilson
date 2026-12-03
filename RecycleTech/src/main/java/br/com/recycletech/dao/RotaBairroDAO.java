package br.com.recycletech.dao;

import br.com.recycletech.model.RotaBairro;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class RotaBairroDAO extends BaseDAO {

    private static final String SELECT
            = "SELECT rb.*, b.nome AS bairro_nome, r.nome AS rota_nome FROM rota_bairro rb "
            + "JOIN bairro b ON b.id = rb.bairro_id JOIN rota r ON r.id = rb.rota_id ";

    private static RotaBairro map(ResultSet rs) throws SQLException {
        RotaBairro rb = new RotaBairro();
        rb.setId(rs.getInt("id"));
        rb.setRotaId(rs.getInt("rota_id"));
        rb.setBairroId(rs.getInt("bairro_id"));
        rb.setOrdem(rs.getInt("ordem"));
        rb.setHorarioPrevisto(getTime(rs, "horario_previsto"));
        rb.setTempoEstimadoMin(getInt(rs, "tempo_estimado_min"));
        rb.setDistanciaKm(getDec(rs, "distancia_km"));
        rb.setObservacao(rs.getString("observacao"));
        rb.setAtivo(rs.getBoolean("ativo"));
        rb.setDataCriacao(getDateTime(rs, "data_criacao"));
        rb.setBairroNome(rs.getString("bairro_nome"));
        rb.setRotaNome(rs.getString("rota_nome"));
        return rb;
    }

    public List<RotaBairro> listarPorRota(int rotaId) {
        return query(SELECT + "WHERE rb.rota_id = ? ORDER BY rb.ordem", RotaBairroDAO::map, rotaId);
    }

    public RotaBairro buscarPorId(int id) {
        return queryOne(SELECT + "WHERE rb.id = ?", RotaBairroDAO::map, id);
    }

    public int proximaOrdem(int rotaId) {
        Integer max = queryOne("SELECT COALESCE(MAX(ordem),0) AS m FROM rota_bairro WHERE rota_id = ?",
                rs -> rs.getInt("m"), rotaId);
        return max + 1;
    }

    public int inserir(RotaBairro rb) {
        int id = insert("INSERT INTO rota_bairro (rota_id, bairro_id, ordem, horario_previsto, tempo_estimado_min, "
                + "distancia_km, observacao, ativo) VALUES (?,?,?,?,?,?,?,?)",
                rb.getRotaId(), rb.getBairroId(), rb.getOrdem(), rb.getHorarioPrevisto(), rb.getTempoEstimadoMin(),
                rb.getDistanciaKm(), rb.getObservacao(), rb.isAtivo());
        rb.setId(id);
        return id;
    }

    public void atualizar(RotaBairro rb) {
        update("UPDATE rota_bairro SET bairro_id=?, ordem=?, horario_previsto=?, tempo_estimado_min=?, distancia_km=?, "
                + "observacao=?, ativo=? WHERE id=?",
                rb.getBairroId(), rb.getOrdem(), rb.getHorarioPrevisto(), rb.getTempoEstimadoMin(),
                rb.getDistanciaKm(), rb.getObservacao(), rb.isAtivo(), rb.getId());
    }

    public void excluir(int id) {
        update("DELETE FROM rota_bairro WHERE id=?", id);
    }
}

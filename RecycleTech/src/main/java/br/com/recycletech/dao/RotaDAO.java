package br.com.recycletech.dao;

import br.com.recycletech.model.Rota;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class RotaDAO extends BaseDAO {

    private static final String SELECT
            = "SELECT r.*, v.placa AS veiculo_placa, f.nome AS motorista_nome FROM rota r "
            + "JOIN veiculo v ON v.id = r.veiculo_id JOIN funcionario f ON f.id = r.motorista_id ";

    private static Rota map(ResultSet rs) throws SQLException {
        Rota r = new Rota();
        r.setId(rs.getInt("id"));
        r.setNome(rs.getString("nome"));
        r.setDiaSemana(rs.getString("dia_semana"));
        r.setTurno(rs.getString("turno"));
        r.setVeiculoId(rs.getInt("veiculo_id"));
        r.setMotoristaId(rs.getInt("motorista_id"));
        r.setHorarioInicio(getTime(rs, "horario_inicio"));
        r.setHorarioFim(getTime(rs, "horario_fim"));
        r.setDistanciaKm(getDec(rs, "distancia_km"));
        r.setObservacao(rs.getString("observacao"));
        r.setAtivo(rs.getBoolean("ativo"));
        r.setDataCriacao(getDateTime(rs, "data_criacao"));
        r.setVeiculoPlaca(rs.getString("veiculo_placa"));
        r.setMotoristaNome(rs.getString("motorista_nome"));
        return r;
    }

    public List<Rota> listar() {
        return query(SELECT + "ORDER BY FIELD(r.dia_semana,'segunda','terca','quarta','quinta','sexta','sabado','domingo'), r.turno",
                RotaDAO::map);
    }

    public List<Rota> listarAtivas() {
        return query(SELECT + "WHERE r.ativo ORDER BY r.nome", RotaDAO::map);
    }

    /** Rotas que passam por um bairro (para sugerir rota no agendamento). */
    public List<Rota> listarPorBairro(int bairroId) {
        return query(SELECT + "JOIN rota_bairro rb ON rb.rota_id = r.id WHERE rb.bairro_id = ? AND r.ativo ORDER BY r.nome",
                RotaDAO::map, bairroId);
    }

    public Rota buscarPorId(int id) {
        return queryOne(SELECT + "WHERE r.id = ?", RotaDAO::map, id);
    }

    public int inserir(Rota r) {
        int id = insert("INSERT INTO rota (nome, dia_semana, turno, veiculo_id, motorista_id, horario_inicio, horario_fim, "
                + "distancia_km, observacao, ativo) VALUES (?,?,?,?,?,?,?,?,?,?)",
                r.getNome(), r.getDiaSemana(), r.getTurno(), r.getVeiculoId(), r.getMotoristaId(),
                r.getHorarioInicio(), r.getHorarioFim(), r.getDistanciaKm(), r.getObservacao(), r.isAtivo());
        r.setId(id);
        return id;
    }

    public void atualizar(Rota r) {
        update("UPDATE rota SET nome=?, dia_semana=?, turno=?, veiculo_id=?, motorista_id=?, horario_inicio=?, horario_fim=?, "
                + "distancia_km=?, observacao=?, ativo=? WHERE id=?",
                r.getNome(), r.getDiaSemana(), r.getTurno(), r.getVeiculoId(), r.getMotoristaId(),
                r.getHorarioInicio(), r.getHorarioFim(), r.getDistanciaKm(), r.getObservacao(), r.isAtivo(), r.getId());
    }

    public void excluir(int id) {
        update("DELETE FROM rota WHERE id=?", id);
    }
}

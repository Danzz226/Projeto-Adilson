package br.com.recycletech.dao;

import br.com.recycletech.model.Veiculo;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class VeiculoDAO extends BaseDAO {

    private static Veiculo map(ResultSet rs) throws SQLException {
        Veiculo v = new Veiculo();
        v.setId(rs.getInt("id"));
        v.setPlaca(rs.getString("placa"));
        v.setModelo(rs.getString("modelo"));
        v.setMarca(rs.getString("marca"));
        v.setAno(getInt(rs, "ano"));
        v.setTipo(rs.getString("tipo"));
        v.setCapacidadeKg(getDec(rs, "capacidade_kg"));
        v.setRenavam(rs.getString("renavam"));
        v.setKmAtual(rs.getInt("km_atual"));
        v.setDataUltimaManutencao(getDate(rs, "data_ultima_manutencao"));
        v.setAtivo(rs.getBoolean("ativo"));
        v.setDataCriacao(getDateTime(rs, "data_criacao"));
        return v;
    }

    public List<Veiculo> listar() {
        return query("SELECT * FROM veiculo ORDER BY placa", VeiculoDAO::map);
    }

    public List<Veiculo> listarAtivos() {
        return query("SELECT * FROM veiculo WHERE ativo ORDER BY placa", VeiculoDAO::map);
    }

    public Veiculo buscarPorId(int id) {
        return queryOne("SELECT * FROM veiculo WHERE id = ?", VeiculoDAO::map, id);
    }

    public int inserir(Veiculo v) {
        int id = insert("INSERT INTO veiculo (placa, modelo, marca, ano, tipo, capacidade_kg, renavam, km_atual, "
                + "data_ultima_manutencao, ativo) VALUES (?,?,?,?,?,?,?,?,?,?)",
                v.getPlaca(), v.getModelo(), v.getMarca(), v.getAno(), v.getTipo(), v.getCapacidadeKg(),
                v.getRenavam(), v.getKmAtual(), v.getDataUltimaManutencao(), v.isAtivo());
        v.setId(id);
        return id;
    }

    public void atualizar(Veiculo v) {
        update("UPDATE veiculo SET placa=?, modelo=?, marca=?, ano=?, tipo=?, capacidade_kg=?, renavam=?, km_atual=?, "
                + "data_ultima_manutencao=?, ativo=? WHERE id=?",
                v.getPlaca(), v.getModelo(), v.getMarca(), v.getAno(), v.getTipo(), v.getCapacidadeKg(),
                v.getRenavam(), v.getKmAtual(), v.getDataUltimaManutencao(), v.isAtivo(), v.getId());
    }

    public void excluir(int id) {
        update("DELETE FROM veiculo WHERE id=?", id);
    }
}

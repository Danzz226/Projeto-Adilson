package br.com.recycletech.dao;

import br.com.recycletech.model.PontoColeta;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class PontoColetaDAO extends BaseDAO {

    private static final String SELECT
            = "SELECT p.*, b.nome AS bairro_nome FROM ponto_coleta p JOIN bairro b ON b.id = p.bairro_id ";

    private static PontoColeta map(ResultSet rs) throws SQLException {
        PontoColeta p = new PontoColeta();
        p.setId(rs.getInt("id"));
        p.setBairroId(rs.getInt("bairro_id"));
        p.setNome(rs.getString("nome"));
        p.setLogradouro(rs.getString("logradouro"));
        p.setNumero(rs.getString("numero"));
        p.setCep(rs.getString("cep"));
        p.setTelefone(rs.getString("telefone"));
        p.setHorarioAbertura(getTime(rs, "horario_abertura"));
        p.setHorarioFechamento(getTime(rs, "horario_fechamento"));
        p.setDiasFuncionamento(rs.getString("dias_funcionamento"));
        p.setLatitude(getDec(rs, "latitude"));
        p.setLongitude(getDec(rs, "longitude"));
        p.setAtivo(rs.getBoolean("ativo"));
        p.setDataCriacao(getDateTime(rs, "data_criacao"));
        p.setBairroNome(rs.getString("bairro_nome"));
        return p;
    }

    public List<PontoColeta> listar() {
        return query(SELECT + "ORDER BY p.nome", PontoColetaDAO::map);
    }

    public List<PontoColeta> listarAtivos() {
        return query(SELECT + "WHERE p.ativo ORDER BY p.nome", PontoColetaDAO::map);
    }

    public PontoColeta buscarPorId(int id) {
        return queryOne(SELECT + "WHERE p.id = ?", PontoColetaDAO::map, id);
    }

    public int inserir(PontoColeta p) {
        int id = insert("INSERT INTO ponto_coleta (bairro_id, nome, logradouro, numero, cep, telefone, horario_abertura, "
                + "horario_fechamento, dias_funcionamento, latitude, longitude, ativo) VALUES (?,?,?,?,?,?,?,?,?,?,?,?)",
                p.getBairroId(), p.getNome(), p.getLogradouro(), p.getNumero(), p.getCep(), p.getTelefone(),
                p.getHorarioAbertura(), p.getHorarioFechamento(), p.getDiasFuncionamento(),
                p.getLatitude(), p.getLongitude(), p.isAtivo());
        p.setId(id);
        return id;
    }

    public void atualizar(PontoColeta p) {
        update("UPDATE ponto_coleta SET bairro_id=?, nome=?, logradouro=?, numero=?, cep=?, telefone=?, horario_abertura=?, "
                + "horario_fechamento=?, dias_funcionamento=?, latitude=?, longitude=?, ativo=? WHERE id=?",
                p.getBairroId(), p.getNome(), p.getLogradouro(), p.getNumero(), p.getCep(), p.getTelefone(),
                p.getHorarioAbertura(), p.getHorarioFechamento(), p.getDiasFuncionamento(),
                p.getLatitude(), p.getLongitude(), p.isAtivo(), p.getId());
    }

    public void excluir(int id) {
        update("DELETE FROM ponto_coleta WHERE id=?", id);
    }
}

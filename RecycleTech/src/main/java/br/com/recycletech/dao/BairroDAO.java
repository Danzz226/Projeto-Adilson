package br.com.recycletech.dao;

import br.com.recycletech.model.Bairro;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class BairroDAO extends BaseDAO {

    private static Bairro map(ResultSet rs) throws SQLException {
        Bairro b = new Bairro();
        b.setId(rs.getInt("id"));
        b.setNome(rs.getString("nome"));
        b.setRegiao(rs.getString("regiao"));
        b.setCidade(rs.getString("cidade"));
        b.setUf(rs.getString("uf"));
        b.setCepInicial(rs.getString("cep_inicial"));
        b.setCepFinal(rs.getString("cep_final"));
        b.setPopulacaoEstimada(getInt(rs, "populacao_estimada"));
        b.setObservacao(rs.getString("observacao"));
        b.setAtivo(rs.getBoolean("ativo"));
        b.setDataCriacao(getDateTime(rs, "data_criacao"));
        return b;
    }

    public List<Bairro> listar() {
        return query("SELECT * FROM bairro ORDER BY nome", BairroDAO::map);
    }

    public List<Bairro> listarAtivos() {
        return query("SELECT * FROM bairro WHERE ativo ORDER BY nome", BairroDAO::map);
    }

    public Bairro buscarPorId(int id) {
        return queryOne("SELECT * FROM bairro WHERE id = ?", BairroDAO::map, id);
    }

    public int inserir(Bairro b) {
        int id = insert("INSERT INTO bairro (nome, regiao, cidade, uf, cep_inicial, cep_final, populacao_estimada, observacao, ativo) "
                + "VALUES (?,?,?,?,?,?,?,?,?)",
                b.getNome(), b.getRegiao(), b.getCidade(), b.getUf(), b.getCepInicial(), b.getCepFinal(),
                b.getPopulacaoEstimada(), b.getObservacao(), b.isAtivo());
        b.setId(id);
        return id;
    }

    public void atualizar(Bairro b) {
        update("UPDATE bairro SET nome=?, regiao=?, cidade=?, uf=?, cep_inicial=?, cep_final=?, populacao_estimada=?, "
                + "observacao=?, ativo=? WHERE id=?",
                b.getNome(), b.getRegiao(), b.getCidade(), b.getUf(), b.getCepInicial(), b.getCepFinal(),
                b.getPopulacaoEstimada(), b.getObservacao(), b.isAtivo(), b.getId());
    }

    public void excluir(int id) {
        update("DELETE FROM bairro WHERE id=?", id);
    }
}

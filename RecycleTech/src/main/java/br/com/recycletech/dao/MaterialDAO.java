package br.com.recycletech.dao;

import br.com.recycletech.model.Material;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class MaterialDAO extends BaseDAO {

    private static Material map(ResultSet rs) throws SQLException {
        Material m = new Material();
        m.setId(rs.getInt("id"));
        m.setCodigo(rs.getString("codigo"));
        m.setNome(rs.getString("nome"));
        m.setCategoria(rs.getString("categoria"));
        m.setUnidadeMedida(rs.getString("unidade_medida"));
        m.setDescricao(rs.getString("descricao"));
        m.setPerigoso(rs.getBoolean("perigoso"));
        m.setInstrucoesDescarte(rs.getString("instrucoes_descarte"));
        m.setValorReferenciaKg(getDec(rs, "valor_referencia_kg"));
        m.setAtivo(rs.getBoolean("ativo"));
        m.setDataCriacao(getDateTime(rs, "data_criacao"));
        return m;
    }

    public List<Material> listar() {
        return query("SELECT * FROM material ORDER BY categoria, nome", MaterialDAO::map);
    }

    public List<Material> listarAtivos() {
        return query("SELECT * FROM material WHERE ativo ORDER BY categoria, nome", MaterialDAO::map);
    }

    public Material buscarPorId(int id) {
        return queryOne("SELECT * FROM material WHERE id = ?", MaterialDAO::map, id);
    }

    public int inserir(Material m) {
        int id = insert("INSERT INTO material (codigo, nome, categoria, unidade_medida, descricao, perigoso, "
                + "instrucoes_descarte, valor_referencia_kg, ativo) VALUES (?,?,?,?,?,?,?,?,?)",
                m.getCodigo(), m.getNome(), m.getCategoria(), m.getUnidadeMedida(), m.getDescricao(),
                m.isPerigoso(), m.getInstrucoesDescarte(), m.getValorReferenciaKg(), m.isAtivo());
        m.setId(id);
        return id;
    }

    public void atualizar(Material m) {
        update("UPDATE material SET codigo=?, nome=?, categoria=?, unidade_medida=?, descricao=?, perigoso=?, "
                + "instrucoes_descarte=?, valor_referencia_kg=?, ativo=? WHERE id=?",
                m.getCodigo(), m.getNome(), m.getCategoria(), m.getUnidadeMedida(), m.getDescricao(),
                m.isPerigoso(), m.getInstrucoesDescarte(), m.getValorReferenciaKg(), m.isAtivo(), m.getId());
    }

    public void excluir(int id) {
        update("DELETE FROM material WHERE id=?", id);
    }
}

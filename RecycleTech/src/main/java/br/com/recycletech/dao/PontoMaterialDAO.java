package br.com.recycletech.dao;

import br.com.recycletech.model.PontoMaterial;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class PontoMaterialDAO extends BaseDAO {

    private static final String SELECT
            = "SELECT pm.*, p.nome AS ponto_nome, m.nome AS material_nome, m.unidade_medida "
            + "FROM ponto_material pm JOIN ponto_coleta p ON p.id = pm.ponto_coleta_id "
            + "JOIN material m ON m.id = pm.material_id ";

    private static PontoMaterial map(ResultSet rs) throws SQLException {
        PontoMaterial pm = new PontoMaterial();
        pm.setId(rs.getInt("id"));
        pm.setPontoColetaId(rs.getInt("ponto_coleta_id"));
        pm.setMaterialId(rs.getInt("material_id"));
        pm.setCapacidadeMaxima(getDec(rs, "capacidade_maxima"));
        pm.setQuantidadeAtual(getDec(rs, "quantidade_atual"));
        pm.setAceitaDesde(getDate(rs, "aceita_desde"));
        pm.setObservacao(rs.getString("observacao"));
        pm.setAtivo(rs.getBoolean("ativo"));
        pm.setDataCriacao(getDateTime(rs, "data_criacao"));
        pm.setDataAtualizacao(getDateTime(rs, "data_atualizacao"));
        pm.setPontoNome(rs.getString("ponto_nome"));
        pm.setMaterialNome(rs.getString("material_nome"));
        pm.setUnidadeMedida(rs.getString("unidade_medida"));
        return pm;
    }

    public List<PontoMaterial> listarPorPonto(int pontoId) {
        return query(SELECT + "WHERE pm.ponto_coleta_id = ? ORDER BY m.nome", PontoMaterialDAO::map, pontoId);
    }

    /** Ecopontos que aceitam determinado material (usado na busca do cidadão). */
    public List<PontoMaterial> listarPorMaterial(int materialId) {
        return query(SELECT + "WHERE pm.material_id = ? AND pm.ativo AND p.ativo ORDER BY p.nome",
                PontoMaterialDAO::map, materialId);
    }

    public PontoMaterial buscarPorId(int id) {
        return queryOne(SELECT + "WHERE pm.id = ?", PontoMaterialDAO::map, id);
    }

    public int inserir(PontoMaterial pm) {
        int id = insert("INSERT INTO ponto_material (ponto_coleta_id, material_id, capacidade_maxima, quantidade_atual, "
                + "aceita_desde, observacao, ativo) VALUES (?,?,?,?,?,?,?)",
                pm.getPontoColetaId(), pm.getMaterialId(), pm.getCapacidadeMaxima(), pm.getQuantidadeAtual(),
                pm.getAceitaDesde(), pm.getObservacao(), pm.isAtivo());
        pm.setId(id);
        return id;
    }

    public void atualizar(PontoMaterial pm) {
        update("UPDATE ponto_material SET material_id=?, capacidade_maxima=?, quantidade_atual=?, aceita_desde=?, "
                + "observacao=?, ativo=? WHERE id=?",
                pm.getMaterialId(), pm.getCapacidadeMaxima(), pm.getQuantidadeAtual(), pm.getAceitaDesde(),
                pm.getObservacao(), pm.isAtivo(), pm.getId());
    }

    public void excluir(int id) {
        update("DELETE FROM ponto_material WHERE id=?", id);
    }
}

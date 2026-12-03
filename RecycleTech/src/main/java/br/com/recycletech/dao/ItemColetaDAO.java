package br.com.recycletech.dao;

import br.com.recycletech.model.ItemColeta;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class ItemColetaDAO extends BaseDAO {

    private static final String SELECT
            = "SELECT i.*, m.nome AS material_nome, m.categoria AS material_categoria FROM item_coleta i "
            + "JOIN material m ON m.id = i.material_id ";

    public ItemColetaDAO() {
    }

    public ItemColetaDAO(Connection c) {
        super(c);
    }

    private static ItemColeta map(ResultSet rs) throws SQLException {
        ItemColeta i = new ItemColeta();
        i.setId(rs.getInt("id"));
        i.setColetaId(rs.getInt("coleta_id"));
        i.setMaterialId(rs.getInt("material_id"));
        i.setPesoKg(getDec(rs, "peso_kg"));
        i.setQuantidade(rs.getInt("quantidade"));
        i.setCondicao(rs.getString("condicao"));
        i.setDestino(rs.getString("destino"));
        i.setValorEstimado(getDec(rs, "valor_estimado"));
        i.setObservacao(rs.getString("observacao"));
        i.setDataCriacao(getDateTime(rs, "data_criacao"));
        i.setMaterialNome(rs.getString("material_nome"));
        i.setMaterialCategoria(rs.getString("material_categoria"));
        return i;
    }

    public List<ItemColeta> listarPorColeta(int coletaId) {
        return query(SELECT + "WHERE i.coleta_id = ? ORDER BY i.id", ItemColetaDAO::map, coletaId);
    }

    public ItemColeta buscarPorId(int id) {
        return queryOne(SELECT + "WHERE i.id = ?", ItemColetaDAO::map, id);
    }

    public int inserir(ItemColeta i) {
        int id = insert("INSERT INTO item_coleta (coleta_id, material_id, peso_kg, quantidade, condicao, destino, "
                + "valor_estimado, observacao) VALUES (?,?,?,?,?,?,?,?)",
                i.getColetaId(), i.getMaterialId(), i.getPesoKg(), i.getQuantidade(), i.getCondicao(),
                i.getDestino(), i.getValorEstimado(), i.getObservacao());
        i.setId(id);
        return id;
    }

    public void excluir(int id) {
        update("DELETE FROM item_coleta WHERE id=?", id);
    }
}

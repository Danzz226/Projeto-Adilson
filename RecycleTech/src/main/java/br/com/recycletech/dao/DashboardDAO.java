package br.com.recycletech.dao;

import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.Map;

/** Indicadores para os painéis (admin e cidadão). */
public class DashboardDAO extends BaseDAO {

    private long contar(String sql, Object... params) {
        Long v = queryOne(sql, rs -> rs.getLong(1), params);
        return v == null ? 0 : v;
    }

    private BigDecimal somar(String sql, Object... params) {
        BigDecimal v = queryOne(sql, rs -> rs.getBigDecimal(1), params);
        return v == null ? BigDecimal.ZERO : v;
    }

    public Map<String, Object> resumoGeral() {
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("pendentes", contar("SELECT COUNT(*) FROM agendamento WHERE status='pendente'"));
        m.put("agendados", contar("SELECT COUNT(*) FROM agendamento WHERE status='agendado'"));
        m.put("concluidos", contar("SELECT COUNT(*) FROM agendamento WHERE status='concluido'"));
        m.put("coletas", contar("SELECT COUNT(*) FROM coleta"));
        m.put("pesoTotal", somar("SELECT SUM(peso_total_kg) FROM coleta"));
        m.put("ecopontos", contar("SELECT COUNT(*) FROM ponto_coleta WHERE ativo"));
        m.put("rotas", contar("SELECT COUNT(*) FROM rota WHERE ativo"));
        m.put("solicitantes", contar("SELECT COUNT(*) FROM solicitante"));
        return m;
    }

    /** Peso recolhido por categoria de material (kg). */
    public Map<String, BigDecimal> pesoPorCategoria() {
        Map<String, BigDecimal> m = new LinkedHashMap<>();
        query("SELECT m.categoria, SUM(i.peso_kg) AS total FROM item_coleta i JOIN material m ON m.id = i.material_id "
                + "GROUP BY m.categoria ORDER BY total DESC",
                rs -> m.put(rs.getString("categoria"), rs.getBigDecimal("total")));
        return m;
    }

    public Map<String, Object> resumoSolicitante(int solicitanteId) {
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("solicitacoes", contar("SELECT COUNT(*) FROM agendamento WHERE solicitante_id=?", solicitanteId));
        m.put("emAndamento", contar("SELECT COUNT(*) FROM agendamento WHERE solicitante_id=? "
                + "AND status IN ('pendente','agendado')", solicitanteId));
        m.put("certificados", contar("SELECT COUNT(*) FROM coleta c JOIN agendamento a ON a.id = c.agendamento_id "
                + "WHERE a.solicitante_id=? AND c.codigo_certificado IS NOT NULL", solicitanteId));
        m.put("pesoTotal", somar("SELECT SUM(c.peso_total_kg) FROM coleta c JOIN agendamento a ON a.id = c.agendamento_id "
                + "WHERE a.solicitante_id=?", solicitanteId));
        return m;
    }
}

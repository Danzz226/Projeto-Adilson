package br.com.recycletech.dao;

import br.com.recycletech.util.Conexao;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Base para todos os DAOs: abre/fecha conexões e executa SQL parametrizado
 * (PreparedStatement — protegido contra SQL injection).
 * Se o DAO for criado com uma Connection, ela é reutilizada (para transações).
 */
public abstract class BaseDAO {

    @FunctionalInterface
    public interface RowMapper<T> {
        T map(ResultSet rs) throws SQLException;
    }

    @FunctionalInterface
    protected interface SqlFn<T> {
        T apply(Connection c) throws SQLException;
    }

    private final Connection compartilhada;

    protected BaseDAO() {
        this(null);
    }

    protected BaseDAO(Connection conexao) {
        this.compartilhada = conexao;
    }

    protected <T> T exec(SqlFn<T> fn) {
        try {
            if (compartilhada != null) {
                return fn.apply(compartilhada);
            }
            try (Connection c = Conexao.getConnection()) {
                return fn.apply(c);
            }
        } catch (SQLException e) {
            throw new DAOException(e.getMessage(), e);
        }
    }

    protected <T> List<T> query(String sql, RowMapper<T> mapper, Object... params) {
        return exec(c -> {
            try (PreparedStatement ps = c.prepareStatement(sql)) {
                bind(ps, params);
                try (ResultSet rs = ps.executeQuery()) {
                    List<T> lista = new ArrayList<>();
                    while (rs.next()) {
                        lista.add(mapper.map(rs));
                    }
                    return lista;
                }
            }
        });
    }

    protected <T> T queryOne(String sql, RowMapper<T> mapper, Object... params) {
        List<T> lista = query(sql, mapper, params);
        return lista.isEmpty() ? null : lista.get(0);
    }

    protected int update(String sql, Object... params) {
        return exec(c -> {
            try (PreparedStatement ps = c.prepareStatement(sql)) {
                bind(ps, params);
                return ps.executeUpdate();
            }
        });
    }

    /** Executa um INSERT e devolve o id gerado. */
    protected int insert(String sql, Object... params) {
        return exec(c -> {
            try (PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                bind(ps, params);
                ps.executeUpdate();
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    return rs.next() ? rs.getInt(1) : 0;
                }
            }
        });
    }

    private static void bind(PreparedStatement ps, Object... params) throws SQLException {
        for (int i = 0; i < params.length; i++) {
            ps.setObject(i + 1, params[i]);
        }
    }

    // ---- leitura de colunas que podem ser NULL ----
    protected static Integer getInt(ResultSet rs, String col) throws SQLException {
        int v = rs.getInt(col);
        return rs.wasNull() ? null : v;
    }

    protected static BigDecimal getDec(ResultSet rs, String col) throws SQLException {
        return rs.getBigDecimal(col);
    }

    protected static LocalDate getDate(ResultSet rs, String col) throws SQLException {
        return rs.getObject(col, LocalDate.class);
    }

    protected static LocalTime getTime(ResultSet rs, String col) throws SQLException {
        return rs.getObject(col, LocalTime.class);
    }

    protected static LocalDateTime getDateTime(ResultSet rs, String col) throws SQLException {
        return rs.getObject(col, LocalDateTime.class);
    }
}

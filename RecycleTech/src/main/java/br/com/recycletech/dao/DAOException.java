package br.com.recycletech.dao;

/** Exceção não verificada para erros de acesso ao banco. */
public class DAOException extends RuntimeException {

    public DAOException(String mensagem, Throwable causa) {
        super(mensagem, causa);
    }

    /** True quando o erro é violação de chave única/estrangeira (SQLState 23xxx). */
    public boolean isViolacaoIntegridade() {
        return getCause() instanceof java.sql.SQLException e
                && e.getSQLState() != null && e.getSQLState().startsWith("23");
    }
}

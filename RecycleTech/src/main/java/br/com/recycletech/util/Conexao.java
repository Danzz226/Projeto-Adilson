package br.com.recycletech.util;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

/**
 * Fábrica de conexões JDBC com o MySQL.
 * Lê as configurações de db.properties (src/main/resources).
 * Variáveis de ambiente DB_URL, DB_USER e DB_PASSWORD têm prioridade.
 */
public final class Conexao {

    private static final String URL;
    private static final String USER;
    private static final String PASSWORD;

    static {
        Properties p = new Properties();
        try (InputStream in = Conexao.class.getClassLoader().getResourceAsStream("db.properties")) {
            if (in != null) {
                p.load(in);
            }
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (IOException | ClassNotFoundException e) {
            throw new ExceptionInInitializerError(e);
        }
        URL = env("DB_URL", p.getProperty("db.url"));
        USER = env("DB_USER", p.getProperty("db.user"));
        PASSWORD = env("DB_PASSWORD", p.getProperty("db.password"));
    }

    private Conexao() {
    }

    private static String env(String nome, String padrao) {
        String v = System.getenv(nome);
        return (v == null || v.isBlank()) ? padrao : v;
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}

package br.com.exemplo.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Database {

    private static final String JDBC_URL = "jdbc:h2:mem:produtos;DB_CLOSE_DELAY=-1;MODE=MySQL";
    private static final String JDBC_USER = "sa";
    private static final String JDBC_PASS = "";

    public static void init() {
        // Cria tabelas e dados de exemplo
        Connection conn = null;
        Statement st = null;
        try {
            Class.forName("org.h2.Driver");
            conn = DriverManager.getConnection(JDBC_URL, JDBC_USER, JDBC_PASS);
            st = conn.createStatement();
            st.execute("CREATE TABLE IF NOT EXISTS produto (" +
                       "id BIGINT AUTO_INCREMENT PRIMARY KEY, " +
                       "nome VARCHAR(120) NOT NULL, " +
                       "preco DECIMAL(10,2) NOT NULL, " +
                       "promocao BOOLEAN NOT NULL DEFAULT FALSE)");
            // Seed simples
            st.execute("INSERT INTO produto (nome, preco, promocao) VALUES " +
                       "('Teclado Mecânico', 299.90, TRUE), " +
                       "('Mouse Óptico', 79.90, FALSE), " +
                       "('Monitor 24', 999.00, TRUE), " +
                       "('Headset USB', 199.00, FALSE)");
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (st != null) try { st.close(); } catch (SQLException ignore) {}
            if (conn != null) try { conn.close(); } catch (SQLException ignore) {}
        }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(JDBC_URL, JDBC_USER, JDBC_PASS);
    }
}

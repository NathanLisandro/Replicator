package database.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class OrigemDAO {

    private final Connection connection;

    private PreparedStatement pstInsert;

    public OrigemDAO(Connection connection) {
        this.connection = connection;
    }

    public ResultSet selectComandoOrigem(final String tabela, String where) throws SQLException {
        String sql = "SELECT * FROM " + tabela;
        if (where != null && !where.isEmpty()) {
            sql += " WHERE " + where;
        }
        pstInsert = connection.prepareStatement(sql);
        System.out.println("SQL Origem: " + sql);
        return pstInsert.executeQuery();
    }
}

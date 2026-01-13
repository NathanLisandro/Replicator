package database.dao;

import database.model.ReplicacaoProcesso;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class ReplicacaoProcessoDAO {

    private Connection connection;

    private static final String SQL_SELECT_ALL =
            "SELECT * FROM TB_REPLICACAO_PROCESSO";

    private static final String SQL_SELECT_BY_ID =
            "SELECT * FROM TB_REPLICACAO_PROCESSO WHERE ID = ?";

    private static final String SQL_INSERT =
            "INSERT INTO TB_REPLICACAO_PROCESSO (PROCESSO, DESCRICAO, HABILITADO) " +
                    "VALUES (?, ?, ?)";

    private static final String SQL_UPDATE =
            "UPDATE TB_REPLICACAO_PROCESSO SET PROCESSO = ?, DESCRICAO = ?, HABILITADO = ? " +
                    "WHERE ID = ?";

    private static final String SQL_DELETE =
            "DELETE FROM TB_REPLICACAO_PROCESSO WHERE ID = ?";

    private PreparedStatement pstSelectAll;
    private PreparedStatement pstSelectById;
    private PreparedStatement pstInsert;
    private PreparedStatement pstUpdate;
    private PreparedStatement pstDelete;

    public ReplicacaoProcessoDAO(Connection connection, PreparedStatement pstSelectById,
                                 PreparedStatement pstInsert,
                                 PreparedStatement pstUpdate,
                                 PreparedStatement pstDelete) throws SQLException {
        this.connection = connection;
        this.pstSelectAll = connection.prepareStatement(SQL_SELECT_ALL);
        this.pstSelectById = connection.prepareStatement(SQL_SELECT_BY_ID);
        this.pstInsert = connection.prepareStatement(SQL_INSERT);
        this.pstUpdate = connection.prepareStatement(SQL_UPDATE);
        this.pstDelete = connection.prepareStatement(SQL_DELETE);
    }
    public ArrayList<ReplicacaoProcesso> selectAll() throws SQLException {
            ArrayList<ReplicacaoProcesso> replicacaoProcessos = new ArrayList<>();
            try (ResultSet resultSet = pstSelectAll.executeQuery()) {
                while (resultSet.next()) {
                    replicacaoProcessos.add(mapResultSetToReplicacaoProcesso(resultSet));
                }
            }
            return replicacaoProcessos;

        }

    private ReplicacaoProcesso mapResultSetToReplicacaoProcesso(ResultSet resultSet) throws SQLException {
        ReplicacaoProcesso replicacaoProcesso = new ReplicacaoProcesso();
            replicacaoProcesso.setId(resultSet.getLong("ID"));
            replicacaoProcesso.setProcesso(resultSet.getString("PROCESSO"));
            replicacaoProcesso.setDescricao(resultSet.getString("DESCRICAO"));
            replicacaoProcesso.setHabilitado(resultSet.getBoolean("HABILITADO"));
        return replicacaoProcesso;
    }

    public ReplicacaoProcesso selectById(long id) throws SQLException {
        pstSelectById.setLong(1, id);
        try (ResultSet resultSet = pstSelectById.executeQuery()) {
            if (resultSet.next()) {
                return  mapResultSetToReplicacaoProcesso(resultSet);
            } else {
                return null;
            }
        }
    }
    public void insert(ReplicacaoProcesso replicacaoProcesso) throws SQLException {
        pstInsert.setString(1, replicacaoProcesso.getProcesso());
        pstInsert.setString(2, replicacaoProcesso.getDescricao());
        pstInsert.setBoolean(3, replicacaoProcesso.isHabilitado());
        pstInsert.executeUpdate();
    }

    public void update(ReplicacaoProcesso replicacaoProcesso) throws SQLException {
        pstUpdate.setString(1, replicacaoProcesso.getProcesso());
        pstUpdate.setString(2, replicacaoProcesso.getDescricao());
        pstUpdate.setBoolean(3, replicacaoProcesso.isHabilitado());
        pstUpdate.setLong(4, replicacaoProcesso.getId());
        pstUpdate.executeUpdate();

    }

}

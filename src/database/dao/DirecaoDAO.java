package database.dao;

import database.model.ReplicacaoDirecao;
import database.model.ReplicacaoProcesso;
import database.model.ReplicacaoProcessoTabela;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class DirecaoDAO {

    private Connection connection;
    private static final String SQL_SELECT_BY_PROCESSO_HABILITADO=
            "SELECT * FROM TB_REPLICACAO_DIRECAO WHERE HABILITADO = true ";

    private static final String SQL_SELECT_ALL =
            "SELECT * FROM TB_REPLICACAO_DIRECAO";

    private static final String SQL_SELECT_BY_ID =
            "SELECT * FROM TB_REPLICACAO_DIRECAO WHERE ID = ?";

    private static final String SQL_INSERT =
            "INSERT INTO TB_REPLICACAO_DIRECAO (DIRECAO_ORIGEM, DIRECAO_DESTINO, USUARIO_ORIGEM, USUARIO_DESTINO, SENHA_ORIGEM, HABILITADO, PROCESSO_ID) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?)";

    private static final String SQL_UPDATE =
            "UPDATE TB_REPLICACAO_DIRECAO SET DIRECAO_ORIGEM = ?, DIRECAO_DESTINO = ?, USUARIO_ORIGEM = ?, USUARIO_DESTINO = ?, SENHA_ORIGEM = ?, HABILITADO = ?, PROCESSO_ID = ? " +
                    "WHERE ID = ?";

    private static final String SQL_DELETE =
            "DELETE FROM TB_REPLICACAO_DIRECAO WHERE ID = ?";

    private PreparedStatement pstInsert;
    private PreparedStatement pstUpdate;
    private PreparedStatement pstDelete;
    private PreparedStatement pstSelectAll;
    private PreparedStatement pstSelectById;
    private PreparedStatement selectByProcessoHabilitado;

    public DirecaoDAO(Connection connection,
                      PreparedStatement pstInsert,
                      PreparedStatement pstUpdate,
                      PreparedStatement pstDelete,
                      PreparedStatement pstSelectAll,
                      PreparedStatement pstSelectById,
                      PreparedStatement selectByProcessoHabilitado) throws Exception {
        this.connection = connection;
        this.pstInsert = connection.prepareStatement(SQL_INSERT);
        this.pstUpdate = connection.prepareStatement(SQL_UPDATE);
        this.pstDelete = connection.prepareStatement(SQL_DELETE);
        this.pstSelectAll = connection.prepareStatement(SQL_SELECT_ALL);
        this.pstSelectById = connection.prepareStatement(SQL_SELECT_BY_ID);
        this.selectByProcessoHabilitado = connection.prepareStatement(SQL_SELECT_BY_PROCESSO_HABILITADO);
    }

    private ArrayList<ReplicacaoDirecao> selectByProcessoHabilitado(long processoId) throws SQLException {
     ArrayList<ReplicacaoDirecao> replicacaoDirecao = new ArrayList<>();
        selectByProcessoHabilitado.setLong(1, processoId);
        try (ResultSet resultSet = selectByProcessoHabilitado.executeQuery()){
            while (resultSet.next()) {
                ReplicacaoDirecao direcao = map(resultSet);

                replicacaoDirecao.add(direcao);
            }
        }
        return replicacaoDirecao;
    }

    public ArrayList<ReplicacaoDirecao> selectAll() throws SQLException {
        ArrayList<ReplicacaoDirecao> tabelas = new ArrayList<>();
        try (ResultSet resultSet = pstSelectAll.executeQuery()) {
            while (resultSet.next()) {
                tabelas.add(map(resultSet));
            }
        }
        return tabelas;
    }

    public ArrayList<ReplicacaoDirecao> selectById(long id) throws SQLException {
        ArrayList<ReplicacaoDirecao> direcoes = new ArrayList<>();
        pstSelectById.setLong(1, id);
        try (ResultSet resultSet = pstSelectById.executeQuery()) {
            while (resultSet.next()) {
                direcoes.add(map(resultSet));
            }
        }
        return direcoes;
    }

    public ArrayList<ReplicacaoDirecao> update(ReplicacaoDirecao direcao) throws SQLException {
        pstUpdate.setString(1, direcao.getDirecao_origem());
        pstUpdate.setString(2, direcao.getDirecao_destino());
        pstUpdate.setString(3, direcao.getUsuario_origem());
        pstUpdate.setString(4, direcao.getUsuario_destino());
        pstUpdate.setString(5, direcao.getSenha_origem());
        pstUpdate.setBoolean(6, direcao.isHabilitado());
        pstUpdate.setLong(7, direcao.getProcesso_id());
        pstUpdate.setLong(8, direcao.getId());
        pstUpdate.executeUpdate();
        return selectById(direcao.getId());
    }

    public void insert(ReplicacaoDirecao direcao) throws SQLException {
        pstInsert.setString(1, direcao.getDirecao_origem());
        pstInsert.setString(2, direcao.getDirecao_destino());
        pstInsert.setString(3, direcao.getUsuario_origem());
        pstInsert.setString(4, direcao.getUsuario_destino());
        pstInsert.setString(5, direcao.getSenha_origem());
        pstInsert.setBoolean(6, direcao.isHabilitado());
        pstInsert.setLong(7, direcao.getProcesso_id());
        pstInsert.executeUpdate();
    }

    public void delete(long id) throws SQLException {
        pstDelete.setLong(1, id);
        pstDelete.executeUpdate();
    }


    public ReplicacaoDirecao map(ResultSet resultSet) throws SQLException {
        ReplicacaoDirecao direcao = new ReplicacaoDirecao();
        direcao.setId(resultSet.getLong("id"));
        direcao.setDirecao_origem(resultSet.getString("direcao_origem"));
        direcao.setDirecao_destino(resultSet.getString("direcao_destino"));
        direcao.setUsuario_origem(resultSet.getString("usuario_origem"));
        direcao.setUsuario_destino(resultSet.getString("usuario_destino"));
        direcao.setSenha_origem(resultSet.getString("senha_origem"));
        direcao.setHabilitado(resultSet.getBoolean("habilitado"));
        direcao.setProcesso_id(resultSet.getLong("processo_id"));
        return direcao;
    }

}

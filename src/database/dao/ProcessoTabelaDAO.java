package database.dao;

import database.model.ReplicacaoProcessoTabela;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class ProcessoTabelaDAO {

    private Connection conexao;

    private static final String SQL_SELECT_BY_PROCESSO_HABILITADO_ORDEM_BY_ORDEM =
            "SELECT * FROM TB_REPLICACAO_PROCESSO_TABELA " +
            "WHERE PROCESSO_ID = ? AND HABILITADO = true " +
            "ORDER BY ORDEM ASC";

    private static final String SQL_SELECT_ALL =
            "SELECT * FROM TB_REPLICACAO_PROCESSO_TABELA";

    private static final String SQL_SELECT_BY_ID =
            "SELECT * FROM TB_REPLICACAO_PROCESSO_TABELA WHERE ID = ?";

    private static final String SQL_INSERT =
            "INSERT INTO TB_REPLICACAO_PROCESSO_TABELA (PROCESSO_ID, TABELA_ORIGEM, TABELA_DESTINO, ORDEM, HABILITADO, DS_WHERE) " +
            "VALUES (?, ?, ?, ?, ?, ?)";

    private static final String SQL_UPDATE =
            "UPDATE TB_REPLICACAO_PROCESSO_TABELA SET PROCESSO_ID = ?, TABELA_ORIGEM = ?, TABELA_DESTINO = ?, ORDEM = ?, HABILITADO = ?, DS_WHERE = ? " +
            "WHERE ID = ?";

    private static final String SQL_DELETE =
            "DELETE FROM TB_REPLICACAO_PROCESSO_TABELA WHERE ID = ?";

    private PreparedStatement pstSelectByProcessoHabilitadoOrdemByOrdem;
    private PreparedStatement pstUpdate;
    private PreparedStatement pstInsert;
    private PreparedStatement pstDelete;
    private PreparedStatement pstSelectAll;
    private PreparedStatement pstSelectById;

    public ProcessoTabelaDAO(Connection conexao,
                             PreparedStatement pstSelectByProcessoHabilitadoOrdemByOrdem,
                             PreparedStatement pstUpdate,
                             PreparedStatement pstInsert,
                             PreparedStatement pstDelete,
                             PreparedStatement pstSelectAll,
                             PreparedStatement pstSelectById) throws SQLException {
        this.conexao = conexao;
        this.pstSelectByProcessoHabilitadoOrdemByOrdem = conexao.prepareStatement(SQL_SELECT_BY_PROCESSO_HABILITADO_ORDEM_BY_ORDEM);
        this.pstUpdate = conexao.prepareStatement(SQL_UPDATE);
        this.pstInsert = conexao.prepareStatement(SQL_INSERT);
        this.pstDelete = conexao.prepareStatement(SQL_DELETE);
        this.pstSelectAll = conexao.prepareStatement(SQL_SELECT_ALL);
        this.pstSelectById = conexao.prepareStatement(SQL_SELECT_BY_ID);
    }

    public ArrayList<ReplicacaoProcessoTabela> selectByProcessoHabilitadoOrdemByOrdem(long processoId) throws SQLException {
        ArrayList<ReplicacaoProcessoTabela> lista = new ArrayList<>();
        pstSelectByProcessoHabilitadoOrdemByOrdem.setLong(1, processoId);
        try (var resultSet = pstSelectByProcessoHabilitadoOrdemByOrdem.executeQuery()) {
            while (resultSet.next()) {
                ReplicacaoProcessoTabela tabela = map(resultSet);
                lista.add(tabela);
            }
        }
        return lista;
    }

    public ArrayList<ReplicacaoProcessoTabela> selectAll() throws SQLException {
        ArrayList<ReplicacaoProcessoTabela> tabelas = new ArrayList<>();
        try (ResultSet resultSet = pstSelectAll.executeQuery()) {
            while (resultSet.next()) {
                tabelas.add(map(resultSet));
            }
        }
        return tabelas;
    }

    public ReplicacaoProcessoTabela selectById(long id) throws SQLException {
        pstSelectById.setLong(1, id);
        try (ResultSet resultSet = pstSelectById.executeQuery()) {
            if (resultSet.next()) {
                return map(resultSet);
            } else {
                return null;
            }
        }
    }

    public void update(ReplicacaoProcessoTabela tabela) throws SQLException {
        pstUpdate.setLong(1, tabela.getProcesso_id());
        pstUpdate.setString(2, tabela.getTabela_origem());
        pstUpdate.setString(3, tabela.getTabela_destino());
        pstUpdate.setInt(4, tabela.getOrdem());
        pstUpdate.setBoolean(5, tabela.isHabilitado());
        pstUpdate.setString(6, tabela.getDs_where());
        pstUpdate.setLong(7, tabela.getId());
        pstUpdate.executeUpdate();
    }

    public void insert(ReplicacaoProcessoTabela tabela) throws SQLException {
        pstInsert.setLong(1, tabela.getProcesso_id());
        pstInsert.setString(2, tabela.getTabela_origem());
        pstInsert.setString(3, tabela.getTabela_destino());
        pstInsert.setInt(4, tabela.getOrdem());
        pstInsert.setBoolean(5, tabela.isHabilitado());
        pstInsert.setString(6, tabela.getDs_where());
        pstInsert.executeUpdate();
    }

    private ReplicacaoProcessoTabela map(ResultSet resultSet) throws SQLException {
        ReplicacaoProcessoTabela tabela = new ReplicacaoProcessoTabela();
        tabela.setId(resultSet.getLong("ID"));
        tabela.setProcesso_id(resultSet.getLong("PROCESSO_ID"));
        tabela.setTabela_origem(resultSet.getString("TABELA_ORIGEM"));
        tabela.setTabela_destino(resultSet.getString("TABELA_DESTINO"));
        tabela.setOrdem(resultSet.getInt("ORDEM"));
        tabela.setHabilitado(resultSet.getBoolean("HABILITADO"));
        tabela.setDs_where(resultSet.getString("DS_WHERE"));
        return tabela;
    }
}

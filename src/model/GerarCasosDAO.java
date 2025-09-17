package model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import util.Conexao;

public class GerarCasosDAO implements GenericoDAO<GerarCasosModel> {

    @Override
    public void salvar(GerarCasosModel caso) throws SQLException {
        Connection conn = null;
        PreparedStatement stmt = null;

        try {
            conn = Conexao.getConexao();
            String sql = "INSERT INTO tb04_Casos(descricao, area, data_caso, pergunta, id_turma) VALUES (?, ?, ?, ?, ?)";
            stmt = conn.prepareStatement(sql);
            stmt.setString(1, caso.getDescricao());
            stmt.setString(2, caso.getArea());
            stmt.setDate(3, java.sql.Date.valueOf(caso.getData()));
            stmt.setString(4, caso.getPerguntas());
            stmt.setInt(5, caso.getTurma());

            stmt.executeUpdate();
            System.out.println("Insert executado com sucesso!");
        } finally {
            if (stmt != null) stmt.close();
            Conexao.fecharConexao();
        }
    }

    @Override
    public void atualizar(GerarCasosModel caso) throws SQLException {
        Connection conn = null;
        PreparedStatement stmt = null;

        try {
            conn = Conexao.getConexao();
            String sql = "UPDATE tb04_Casos SET descricao = ?, area = ?, data_caso = ?, pergunta = ?, id_turma = ? WHERE id_caso = ?";
            stmt = conn.prepareStatement(sql);
            stmt.setString(1, caso.getDescricao());
            stmt.setString(2, caso.getArea());
            stmt.setDate(3, java.sql.Date.valueOf(caso.getData()));
            stmt.setString(4, caso.getPerguntas());
            stmt.setInt(5, caso.getTurma());
            stmt.setInt(6, caso.getId_caso());

            stmt.executeUpdate();
        } finally {
            if (stmt != null) stmt.close();
            Conexao.fecharConexao();
        }
    }

    @Override
    public void excluir(int id) throws SQLException {
        Connection conn = null;
        PreparedStatement stmt = null;

        try {
            conn = Conexao.getConexao();
            String sql = "DELETE FROM tb04_Casos WHERE id_caso = ?";
            stmt = conn.prepareStatement(sql);
            stmt.setInt(1, id);
            stmt.executeUpdate();
            System.out.println("Caso com ID " + id + " excluído com sucesso!");
        } finally {
            if (stmt != null) stmt.close();
            Conexao.fecharConexao();
        }
    }

    @Override
    public GerarCasosModel buscarPorId(int id) throws SQLException {
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            conn = Conexao.getConexao();
            String sql = "SELECT * FROM tb04_Casos WHERE id_caso = ?";
            stmt = conn.prepareStatement(sql);
            stmt.setInt(1, id);
            rs = stmt.executeQuery();

            if (rs.next()) {
                GerarCasosModel caso = new GerarCasosModel();
                caso.setId_caso(rs.getInt("id_caso"));
                caso.setData(rs.getDate("data_caso").toLocalDate());
                caso.setDescricao(rs.getString("descricao"));
                caso.setArea(rs.getString("area"));
                caso.setId_turma(rs.getInt("id_turma"));
                caso.setPerguntas(rs.getString("pergunta"));
                caso.setTurma(rs.getInt("id_turma"));
                return caso;
            }

            return null;
        } finally {
            if (rs != null) rs.close();
            if (stmt != null) stmt.close();
            Conexao.fecharConexao();
        }
    }

    @Override
    public List<GerarCasosModel> buscarTodos() throws SQLException {
        List<GerarCasosModel> lista = new ArrayList<>();
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            conn = Conexao.getConexao();
            String sql = "SELECT id_caso, data_caso, descricao, area, id_turma, pergunta FROM tb04_Casos";
            stmt = conn.prepareStatement(sql);
            rs = stmt.executeQuery();

            while (rs.next()) {
                GerarCasosModel caso = new GerarCasosModel();
                caso.setId_caso(rs.getInt("id_caso"));
                caso.setData(rs.getDate("data_caso").toLocalDate());
                caso.setDescricao(rs.getString("descricao"));
                caso.setArea(rs.getString("area"));
                caso.setId_turma(rs.getInt("id_turma"));
                caso.setPerguntas(rs.getString("pergunta"));
                caso.setTurma(rs.getInt("id_turma"));
                lista.add(caso);
            }

            return lista;
        } finally {
            if (rs != null) rs.close();
            if (stmt != null) stmt.close();
            Conexao.fecharConexao();
        }
    }

    public List<Integer> listarIdsTurmas() throws SQLException {
        List<Integer> lista = new ArrayList<>();
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            conn = Conexao.getConexao();
            String sql = "SELECT id_turma FROM tb05_Turma";
            stmt = conn.prepareStatement(sql);
            rs = stmt.executeQuery();

            while (rs.next()) {
                lista.add(rs.getInt("id_turma"));
            }

            return lista;
        } finally {
            if (rs != null) rs.close();
            if (stmt != null) stmt.close();
            Conexao.fecharConexao();
        }
    }
}

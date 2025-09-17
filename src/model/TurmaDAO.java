package model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;
import util.Conexao;

public class TurmaDAO implements GenericoDAO<Turma>{
    
 
    @Override
    public void salvar(Turma turma) throws SQLException {
        Connection conn = null;
        PreparedStatement stmt = null;

        try {
            conn = Conexao.getConexao();
            String sql = "INSERT INTO tb05_Turma(id_turma, curso, periodo, turno) VALUES (?, ?, ?, ?)";
            stmt = conn.prepareStatement(sql);
            stmt.setInt(1, turma.getId_turma());
            stmt.setString(2, turma.getCurso());
            stmt.setString(3, turma.getPeriodo());
            stmt.setString(4, turma.getTurno());

            stmt.executeUpdate();
            System.out.println("Turma inserida com sucesso!");
        } finally {
            if (stmt != null) stmt.close();
            Conexao.fecharConexao();
        }
    }

    @Override
    public void atualizar(Turma entidade) throws SQLException {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void excluir(int id) throws SQLException {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Turma buscarPorId(int id) throws SQLException {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<Turma> buscarTodos() throws SQLException {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

   
}

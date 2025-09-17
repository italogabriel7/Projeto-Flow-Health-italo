package model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import util.Conexao;

public class LoginDAO implements GenericoDAO<Login> {

    // Método de autenticação
    public boolean autenticar(String email, String senha) throws SQLException {
        Connection conn = Conexao.getConexao();

        String sql = "SELECT * FROM tb01_Usuario WHERE email = ? AND senha = ?";
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setString(1, email);
        stmt.setString(2, senha);

        ResultSet rs = stmt.executeQuery();
        boolean autenticado = rs.next(); // Se existir, está autenticado

        rs.close();
        stmt.close();
        Conexao.fecharConexao();

        return autenticado;
    }

    @Override
    public void salvar(Login login) throws SQLException {
        throw new UnsupportedOperationException("Inserção de usuários desabilitada.");
    }

    @Override
    public void atualizar(Login entidade) throws SQLException {
        throw new UnsupportedOperationException("Atualização de usuários não implementada.");
    }

    @Override
    public void excluir(int id) throws SQLException {
        throw new UnsupportedOperationException("Exclusão de usuários não implementada.");
    }

    @Override
    public Login buscarPorId(int id) throws SQLException {
        throw new UnsupportedOperationException("Busca de usuários por ID não implementada.");
    }

    @Override
    public List<Login> buscarTodos() throws SQLException {
        throw new UnsupportedOperationException("Busca de todos os usuários não implementada.");
    }
}

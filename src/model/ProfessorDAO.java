
package model;

import java.sql.SQLException;
import java.util.List;


public class ProfessorDAO implements GenericoDAO<Professor> {

    @Override
    public void salvar(Professor entidade) throws SQLException {
        throw new UnsupportedOperationException("Not supported yet."); 
    }

    @Override
    public void atualizar(Professor entidade) throws SQLException {
        throw new UnsupportedOperationException("Not supported yet."); 
    }

    @Override
    public void excluir(int id) throws SQLException {
        throw new UnsupportedOperationException("Not supported yet."); 
    }

    @Override
    public Professor buscarPorId(int id) throws SQLException {
        throw new UnsupportedOperationException("Not supported yet."); 
    }

    @Override
    public List<Professor> buscarTodos() throws SQLException {
        throw new UnsupportedOperationException("Not supported yet."); 
        
    }
    
    
    
}

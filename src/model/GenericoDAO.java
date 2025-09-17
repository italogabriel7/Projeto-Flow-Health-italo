package model;

import java.util.List;
import java.sql.SQLException;



public interface GenericoDAO<T> {
    void salvar(T entidade) throws SQLException;
    void atualizar(T entidade) throws SQLException;
    void excluir(int id) throws SQLException;
    T buscarPorId(int id) throws SQLException;
    List<T> buscarTodos() throws SQLException;
}

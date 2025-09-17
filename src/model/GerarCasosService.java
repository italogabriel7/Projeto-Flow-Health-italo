
package model;

import java.sql.SQLException;
import java.util.List;

public class GerarCasosService {
    
    public List<GerarCasosModel> listarCasos() throws Exception {
        GerarCasosDAO dao = new GerarCasosDAO();
        return dao.buscarTodos();}
    
    public List<Integer> listarIdsTurmas() throws Exception {
    GerarCasosDAO dao = new GerarCasosDAO();
    return dao.listarIdsTurmas();
}

    
     public void salvar(GerarCasosModel caso) throws Exception{ 
         if(caso.getDescricao() == null || caso.getDescricao().isEmpty()){
         System.out.println("A descricao não pode ser vazia");
            throw new Exception("A descricao não pode ser vazia");
         }
         else if(caso.getArea() == null || caso.getArea().isEmpty() ){
         System.out.println("A area não pode ser vazia");
            throw new Exception("A area não pode ser vazia");
         }
          else if(caso.getData()== null ){
         System.out.println("A data não pode ser vazia");
            throw new Exception("A data não pode ser vazia");
         }
         else if(caso.getPerguntas()== null || caso.getPerguntas().isEmpty() ){
         System.out.println("A pergunta não pode ser vazia");
            throw new Exception("A pergunta não pode ser vazia");
         }
          else if(caso.getTurma()== null ){
         System.out.println("A turma não pode ser vazia");
            throw new Exception("A turma não pode ser vazia");
         }
         else{
         System.out.println("Cadastrando na base de dados");
         
         GerarCasosDAO dao = new GerarCasosDAO();
         try{
         dao.salvar(caso);
         } catch (SQLException e){
              System.out.println(e.getSQLState());
             throw new Exception("Erro ao inserir no banco de dados");
         }
       }
         
         //Buscar na base de dados se ja existe um caso com a mesma turma
     }
     
     public void excluirCaso(int idCaso) throws Exception {
    GerarCasosDAO dao = new GerarCasosDAO();
    try {
        dao.excluir(idCaso);
    } catch (SQLException e) {
        System.out.println(e.getSQLState());
        throw new Exception("Erro ao excluir caso no banco de dados");
    }
}
public void atualizar(GerarCasosModel caso) throws Exception {
    if (caso.getDescricao() == null || caso.getDescricao().isEmpty()) {
        throw new Exception("A descrição não pode ser vazia.");
    }
    if (caso.getArea() == null || caso.getArea().isEmpty()) {
        throw new Exception("A área não pode ser vazia.");
    }
    if (caso.getData() == null) {
        throw new Exception("A data não pode ser vazia.");
    }
    if (caso.getPerguntas() == null || caso.getPerguntas().isEmpty()) {
        throw new Exception("A pergunta não pode ser vazia.");
    }
    if (caso.getTurma() == null) {
        throw new Exception("A turma não pode ser vazia.");
    }

    GerarCasosDAO dao = new GerarCasosDAO();
    try {
        dao.atualizar(caso);
    } catch (SQLException e) {
        throw new Exception("Erro ao atualizar caso no banco de dados.");
    }
}



}

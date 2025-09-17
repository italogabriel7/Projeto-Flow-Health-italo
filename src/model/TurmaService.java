
package model;

import java.sql.SQLException;

public class TurmaService {
    
    public void salvar(Turma turma) throws Exception{
        
    if (turma.getId_turma()== null) {

        System.out.println("A matricula não pode esta vazio");
            throw new Exception("A matricula não pode ser vazia");
    }
    else if (turma.getCurso()== null || turma.getCurso().isEmpty()){
        System.out.println("O curso não pode esta vazio");
            throw new Exception("O curso não pode ser vazia");
    }
      else if (turma.getPeriodo()== null || turma.getPeriodo().isEmpty()){
        System.out.println("O periodo não pode esta vazio");
            throw new Exception("O periodo não pode ser vazia");
    }
      else if (turma.getTurno()== null || turma.getTurno().isEmpty()){
        System.out.println("O turno não pode esta vazio");
            throw new Exception("O turno não pode ser vazia");
    }
    else{
         System.out.println("Cadastrando na base de dados");
         
         TurmaDAO dao = new TurmaDAO();
         try{
         dao.salvar(turma);
         }catch(SQLException e){
             System.out.println(e);
             throw new Exception("Erro ao inserir no banco de dados");
         }
      }
   }
 }


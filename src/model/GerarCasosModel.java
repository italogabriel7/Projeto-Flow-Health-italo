
package model;

import java.time.LocalDate;


public class GerarCasosModel {
      private int id_caso;
  private String area;
   private LocalDate data;
   private String descricao;
   private String perguntas;
   private Integer turma; 
   private int id_turma;
   
    public GerarCasosModel(){
    }

    public GerarCasosModel(int id_caso, String area, LocalDate data, String descricao, String perguntas, Integer turma, int id_turma) {
        this.id_caso = id_caso;
        this.area = area;
        this.data = data;
        this.descricao = descricao;
        this.perguntas = perguntas;
        this.turma = turma;
        this.id_turma = id_turma;
    }

    public int getId_caso() {
        return id_caso;
    }

    public void setId_caso(int id_caso) {
        this.id_caso = id_caso;
    }

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getPerguntas() {
        return perguntas;
    }

    public void setPerguntas(String perguntas) {
        this.perguntas = perguntas;
    }

    public Integer getTurma() {
        return turma;
    }

    public void setTurma(Integer turma) {
        this.turma = turma;
    }

    public int getId_turma() {
        return id_turma;
    }

    public void setId_turma(int fkidTurma) {
        this.id_turma = fkidTurma;
    }

   
    
}

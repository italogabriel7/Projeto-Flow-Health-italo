package model;


public class Turma {
 private Integer id_turma;
 private String periodo;
 private String turno;
 private String curso;
 private int fkidProfessor;
 private int fkidCasos_clinicos;

    public Turma() {
    }

    public Turma(Integer id_turma, String periodo, String turno, String curso, int fkidProfessor, int fkidCasos_clinicos) {
        this.id_turma = id_turma;
        this.periodo = periodo;
        this.turno = turno;
        this.curso = curso;
        this.fkidProfessor = fkidProfessor;
        this.fkidCasos_clinicos = fkidCasos_clinicos;
    }

    public Integer getId_turma() {
        return id_turma;
    }

    public void setId_turma(Integer id_turma) {
        this.id_turma = id_turma;
    }

   
    public String getPeriodo() {
        return periodo;
    }

    public void setPeriodo(String periodo) {
        this.periodo = periodo;
    }

    public String getTurno() {
        return turno;
    }

    public void setTurno(String turno) {
        this.turno = turno;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    public int getFkidProfessor() {
        return fkidProfessor;
    }

    public void setFkidProfessor(int fkidProfessor) {
        this.fkidProfessor = fkidProfessor;
    }

    public int getFkidCasos_clinicos() {
        return fkidCasos_clinicos;
    }

    public void setFkidCasos_clinicos(int fkidCasos_clinicos) {
        this.fkidCasos_clinicos = fkidCasos_clinicos;
    }

    @Override
    public String toString() {
        return String.valueOf(getId_turma());
    }
    
    
    
}
    
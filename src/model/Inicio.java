package model;

public class Inicio {
    private int taxadeocupacao;
    private int ocupado;
    private int total;
    private String consultashoje;
    private String emergencia;

public Inicio(){
    
}

    public Inicio(int taxadeocupacao, int ocupado, int total, String consultashoje, String emergencia) {
        this.taxadeocupacao = taxadeocupacao;
        this.ocupado = ocupado;
        this.total = total;
        this.consultashoje = consultashoje;
        this.emergencia = emergencia;
    }

    public int getTaxadeocupacao() {
        return taxadeocupacao;
    }

    public void setTaxadeocupacao(int taxadeocupacao) {
        this.taxadeocupacao = taxadeocupacao;
    }

    public int getOcupado() {
        return ocupado;
    }

    public void setOcupado(int ocupado) {
        this.ocupado = ocupado;
    }

    public int getTotal() {
        return total;
    }

    public void setTotal(int total) {
        this.total = total;
    }

    public String getConsultashoje() {
        return consultashoje;
    }

    public void setConsultashoje(String consultashoje) {
        this.consultashoje = consultashoje;
    }

    public String getEmergencia() {
        return emergencia;
    }

    public void setEmergencia(String emergencia) {
        this.emergencia = emergencia;
    }





}





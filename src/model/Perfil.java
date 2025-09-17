package model;

public class Perfil {
    private String nome_completo;
    private String email;
    private String cargo;
    private String endereco;
    private String estado;
    private String cidade;
    private String cep;
    
    
 public Perfil(){
 }

    public Perfil(String nome_completo, int telefone, String email, String cargo, String endereço, String estado, String cidade, String cep) {
        this.nome_completo = nome_completo;
        this.email = email;
        this.cargo = cargo;
        this.endereco = endereco;
        this.estado = estado;
        this.cidade = cidade;
        this.cep = cep;
    }

    public String getNome_completo() {
        return nome_completo;
    }

    public void setNome_completo(String nome_completo) {
        this.nome_completo = nome_completo;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereço) {
        this.endereco = endereço;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    public String getCep() {
        return cep;
    }

    public void setCep(String cep) {
        this.cep = cep;
    }
 
 
}

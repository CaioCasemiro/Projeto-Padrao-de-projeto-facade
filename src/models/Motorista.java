package models;

public class Motorista {
    private int idMotorista;
    private String nomeMotorista;
    private String cnh;

    public Motorista(int idMotorista, String nomeMotorista, String cnh){
        this.idMotorista = idMotorista;
        this.nomeMotorista =nomeMotorista;
        this.cnh = cnh;
    }

    public int getIdMotorista(){
        return idMotorista;
    }

    public String getNomeMotorista(){
        return nomeMotorista;
    }

    public String getCnh(){
        return cnh;
    }

    public void setIdMotorista(int idMotorista){
        this.idMotorista = idMotorista;
    }

    public void setNomeMotorista(String nomeMotorista){
        this.nomeMotorista = nomeMotorista;
    }

    public void setCnh(String cnh){
        this.cnh = cnh;
    }
}

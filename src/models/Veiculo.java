package models;

public class Veiculo {
    private int idVeiculo;
    private String placa;
    private String modelo;
    private int kmVeiculo;

    public Veiculo(int idVeiculo, String placa, String modelo, int kmVeiculo){
        this.idVeiculo = idVeiculo;
        this.placa = placa;
        this.modelo = modelo;
        this.kmVeiculo = kmVeiculo;
    }

    public int getIdVeiculo(){
        return idVeiculo;
    }

    public String getPlaca(){
        return placa;
    }

    public String getModelo(){
        return modelo;
    }

    public int getKmVeiculo(){
        return kmVeiculo;
    }

    public void setIdVeiculo(int idVeiculo){
        this.idVeiculo = idVeiculo;
    }

    public void setPlaca(String placa){
        this.placa = placa;
    }

    public void setModelo(String modelo){
        this.modelo = modelo;
    }

    public void setKmVeiculo(int kmVeiculo){
        this.kmVeiculo = kmVeiculo;
    }
}
package models;

public class Viagem {
    private int idViagem;
    private Motorista motorista;
    private Veiculo veiculo;
    private String origem;
    private String destino;

    public Viagem(int idViagem, Motorista motorista, Veiculo veiculo, String origem, String destino){
        this.idViagem = idViagem;
        this.motorista = motorista;
        this.veiculo = veiculo;
        this.origem = origem;
        this.destino = destino;
    }

    public int getIdViagem(){
        return idViagem;
    }

    public Motorista getMotorista(){
        return motorista;
    }

    public Veiculo getVeiculo(){
        return veiculo;
    }

    public String getOrigem(){
        return origem;
    }

    public String getDestino(){
        return destino;
    }

    public void setIdViagem(int idViagem){
        this.idViagem = idViagem;
    }

    public void setMotorista(Motorista motorista){
        this.motorista = motorista;
    }

    public void setVeiculo(Veiculo veiculo){
        this.veiculo = veiculo;
    }

    public void setOrigem(String origem){
        this.origem = origem;
    }

    public void setDestino(String destino){
        this.destino = destino;
    }
}

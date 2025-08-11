package services;
import java.util.List;
import java.util.ArrayList;
import models.*;


public class ViagemService {
    private List<Viagem> viagens = new ArrayList<>();

    public void cadastrarViagem(Viagem viagem){
        viagens.add(viagem);
        System.out.println("Viagem cadastrada! Origem: " + viagem.getOrigem() + ", Destino: " + viagem.getDestino() + ", com o motorista: " + viagem.getMotorista().getNomeMotorista() + ", no veículo: " + viagem.getVeiculo().getModelo());
    }

    public void listarViagens(){
        for (Viagem v : viagens){
            System.out.println("Viagem " + v.getIdViagem() + ", Origem: " + v.getOrigem() + ", Destino: " + v.getDestino() + ", com o motorista: " + v.getMotorista().getNomeMotorista() + ", no veículo: " + v.getVeiculo().getModelo());
        }
    }
}

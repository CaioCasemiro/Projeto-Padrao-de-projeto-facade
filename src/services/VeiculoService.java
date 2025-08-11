package services;
import java.util.List;
import java.util.ArrayList;
import models.*;


public class VeiculoService {
    private List<Veiculo> veiculos = new ArrayList<>();

    public void cadastrarVeiculo(Veiculo veiculo){
        veiculos.add(veiculo);
        System.out.println("Veículo cadastrado: " + veiculo.getModelo());
    }

    public void listarVeiculos(){
        for (Veiculo m : veiculos) {
            System.out.println("Nome: " + m.getModelo() + ", placa: " + m.getPlaca());
        }
    }
}

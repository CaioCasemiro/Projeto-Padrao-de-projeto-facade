package services;
import java.util.List;
import java.util.ArrayList;
import models.*;


public class MotoristaService {
    private List<Motorista> motoristas = new ArrayList<>();

    public void cadastrarMotorista(Motorista motorista){
        motoristas.add(motorista);
        System.out.println("Motorista cadastrado: " + motorista.getNomeMotorista());
    }

    public void listarMotoristas(){
        for (Motorista m : motoristas) {
            System.out.println("Nome: " + m.getNomeMotorista() + ", CNH: " + m.getCnh());
        }
    }
}

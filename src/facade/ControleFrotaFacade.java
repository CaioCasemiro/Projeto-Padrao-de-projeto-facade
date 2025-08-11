package facade;
import services.*;
import models.*;


public class ControleFrotaFacade {
    private MotoristaService motoristaService;
    private VeiculoService veiculoService;
    private ViagemService viagemService;

    public ControleFrotaFacade(){
        motoristaService = new MotoristaService();
        veiculoService = new VeiculoService();
        viagemService = new ViagemService();
    }

    public void cadastrarMotorista(Motorista motorista){
        motoristaService.cadastrarMotorista(motorista);
    }

    public void cadastrarVeiculo(Veiculo veiculo){
        veiculoService.cadastrarVeiculo(veiculo);
    }

    public void cadastrarViagem(Viagem viagem){
        viagemService.cadastrarViagem(viagem);
    }

    public void listarMotoristas(){
        motoristaService.listarMotoristas();
    }

    public void listarVeiculos(){
        veiculoService.listarVeiculos();
    }

    public void listarViagens(){
        viagemService.listarViagens();
    }
}

package app;

import models.*;
import facade.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ControleFrotaFacade fachada = new ControleFrotaFacade();
        Scanner scanner = new Scanner(System.in);

        int opcao;

        do {
            System.out.println("\n==== MENU ====");
            System.out.println("1. Cadastrar motorista");
            System.out.println("2. Cadastrar veículo");
            System.out.println("3. Cadastrar viagem");
            System.out.println("4. Listar motoristas");
            System.out.println("5. Listar veículos");
            System.out.println("6. Listar viagens");
            System.out.println("7. Fechar sistema");
            System.out.print("Escolha uma opção: ");
            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1:
                    System.out.print("ID do motorista: ");
                    int idMotorista = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Nome do motorista: ");
                    String nomeMotorista = scanner.nextLine();

                    System.out.print("CNH do motorista: ");
                    String cnh = scanner.nextLine();

                    Motorista motorista = new Motorista(idMotorista, nomeMotorista, cnh);
                    fachada.cadastrarMotorista(motorista);
                    break;

                case 2:
                    System.out.print("ID do veículo: ");
                    int idVeiculo = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Placa do veículo: ");
                    String placa = scanner.nextLine();

                    System.out.print("Modelo do veículo: ");
                    String modelo = scanner.nextLine();

                    System.out.print("KM do veículo: ");
                    int km = scanner.nextInt();
                    scanner.nextLine();

                    Veiculo veiculo = new Veiculo(idVeiculo, placa, modelo, km);
                    fachada.cadastrarVeiculo(veiculo);
                    break;

                case 3:
                    System.out.print("ID da viagem: ");
                    int idViagem = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Origem: ");
                    String origem = scanner.nextLine();

                    System.out.print("Destino: ");
                    String destino = scanner.nextLine();

                    System.out.print("ID do motorista da viagem: ");
                    int idMotoristaViagem = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Nome do motorista: ");
                    String nomeMotoristaViagem = scanner.nextLine();

                    System.out.print("CNH do motorista: ");
                    String cnhViagem = scanner.nextLine();

                    Motorista motoristaViagem = new Motorista(idMotoristaViagem, nomeMotoristaViagem, cnhViagem);

                    System.out.print("ID do veículo da viagem: ");
                    int idVeiculoViagem = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Placa do veículo: ");
                    String placaViagem = scanner.nextLine();

                    System.out.print("Modelo do veículo: ");
                    String modeloViagem = scanner.nextLine();

                    System.out.print("KM do veículo: ");
                    int kmViagem = scanner.nextInt();
                    scanner.nextLine();

                    Veiculo veiculoViagem = new Veiculo(idVeiculoViagem, placaViagem, modeloViagem, kmViagem);

                    Viagem viagem = new Viagem(idViagem, motoristaViagem, veiculoViagem, origem, destino);
                    fachada.cadastrarViagem(viagem);
                    break;

                case 4:
                    fachada.listarMotoristas();
                    break;

                case 5:
                    fachada.listarVeiculos();
                    break;

                case 6:
                    fachada.listarViagens();
                    break;

                case 7:
                    System.out.println("Encerrando o sistema...");
                    break;

                default:
                    System.out.println("Opção inválida.");
            }
        } while (opcao != 7);

        scanner.close();
    }
}

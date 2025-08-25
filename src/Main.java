import Consulta.ConsultaViaCEP;
import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException, InterruptedException {
        Scanner scanner = new Scanner(System.in);
        ConsultaViaCEP consulta = new ConsultaViaCEP();

        Menu();
        int escolha = scanner.nextInt();
        scanner.nextLine();

        switch (escolha){
            case 1: {
                System.out.print("Digite o CEP: ");
                String userResponse = scanner.nextLine();
                String resposta = String.valueOf(consulta.buscaCEP(userResponse));
                System.out.println(resposta);
                break;
            }
            case 2: {
                int escolhaCase2 = 1;
                while (escolhaCase2 == 1) {
                    System.out.print("Digite o CEP: ");
                    String userResponse = scanner.nextLine();

                    String resposta = String.valueOf(consulta.buscaCEP(userResponse));
                    System.out.println(resposta);

                    System.out.print("Digite 1 para continuar ou 0 para sair: ");
                    if (scanner.hasNextInt()) {
                        escolhaCase2 = scanner.nextInt();
                        scanner.nextLine();
                    } else {
                        System.out.println("Entrada inválida. Encerrando.");
                        escolhaCase2 = 0;
                        scanner.nextLine();
                    }
                }
                break;
            }
        }
        System.out.println("O programa terminou corretamente");
    }
    public static void Menu() {
        System.out.println("=============MENU=============");
        System.out.println("01 - Consultar um CEP");
        System.out.println("02 - Consultar multiplos CEP");
        System.out.println("03 - Sair");
        System.out.print("Escolha uma Opção: ");
    }
}
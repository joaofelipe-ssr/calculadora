//CALCULADORA SIMPLES PARA PRATICAR A LÓGICA
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("-------CALCULADORA-------");
            System.out.println("Qual operação você quer fazer: ");
            System.out.println("[1] SOMA");
            System.out.println("[2] SUBTRAÇÃO");
            System.out.println("[3] MULTIPLICAÇÃO");
            System.out.println("[4] DIVISÃO");
            System.out.println("[5] SAIR");
            System.out.println("_______________________________");
            opcao = scanner.nextInt();

            if (opcao == 5) {
                System.out.println("Saindo da calculadora...");
            } else if (opcao < 1 || opcao > 4) {
                System.out.println("Opção inválida!");
            } else {
                System.out.print("Quantos números você vai digitar: ");
                int N = scanner.nextInt();
                System.out.println("_______________________________");

                if (N <= 0) {
                    System.out.println("Quantidade inválida! É preciso digitar pelo menos 1 número.");
                } else {
                    System.out.print("Digite o 1º valor: ");
                    double resultado = scanner.nextDouble();

                    for (int i = 1; i < N; i++) {
                        System.out.print("Digite o " + (i + 1) + "º valor: ");
                        double valor = scanner.nextDouble();

                        switch (opcao) {
                            case 1 -> resultado += valor;
                            case 2 -> resultado -= valor;
                            case 3 -> resultado *= valor;
                            case 4 -> {
                                if (valor != 0) {
                                    resultado /= valor;
                                } else {
                                    System.out.println("Erro: Divisão por zero!");
                                }
                            }
                        }
                    }
                    System.out.println("_______________________________");
                    System.out.printf("Resultado: %.2f%n", resultado);
                }
            }
        } while (opcao != 5);
    }
}

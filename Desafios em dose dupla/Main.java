import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite o nome do titular:");
        String nome = scanner.nextLine();

        ContaBancaria conta = new ContaBancaria(nome);

        int opcao;

        do {
            System.out.println("\n1 - Depositar");
            System.out.println("2 - Sacar");
            System.out.println("3 - Ver saldo");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            opcao = scanner.nextInt();

            if (opcao == 1) {
                System.out.print("Digite o valor para depósito: ");
                double valor = scanner.nextDouble();
                conta.depositar(valor);

            } else if (opcao == 2) {
                System.out.print("Digite o valor para saque: ");
                double valor = scanner.nextDouble();
                conta.sacar(valor);

            } else if (opcao == 3) {
                System.out.println("Saldo atual: " + conta.getSaldo());

            } else if (opcao == 0) {
                System.out.println("Encerrando programa...");

            } else {
                System.out.println("Opção inválida.");
            }

        } while (opcao != 0);

        scanner.close();
    }
}
import java.util.Scanner;
import java.util.Locale;

public class ContaTerminal {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        // Declaração das variáveis para armazenar as informações da conta
        int numeroConta = 0;
        String agencia;
        String nomeCliente;
        double saldo = 0.0;

        System.out.print("Por favor, digite o número da Agência: ");
        agencia = sc.nextLine();

        while (true) {
            System.out.print("Digite o número da conta: ");
            if (sc.hasNextInt()) {
                numeroConta = sc.nextInt();
                sc.nextLine(); // Consumir a quebra de linha pendente após a leitura do número da conta
                if (numeroConta > 0) {
                    break;
                } else {
                    System.out.println("Número da conta deve ser positivo.");
                }
            } else {
                System.out.println("Entrada inválida. Por favor, digite um número inteiro.");
                sc.nextLine();
            }
        }

        System.out.print("Digite o nome do cliente: ");
        nomeCliente = sc.nextLine();

        while (true) {
            System.out.print("Digite o saldo da conta: ");
            if (sc.hasNextDouble()) {
                saldo = sc.nextDouble();
                sc.nextLine(); // Consumir a quebra de linha pendente
                break;
            } else {
                System.out.println("Entrada inválida. Por favor, digite um número decimal válido.");
                sc.nextLine();
            }
        }

        sc.close();

        System.out.println("Olá " + nomeCliente + ", obrigado por criar uma conta em nosso banco, sua agência é "
                + agencia + ", conta " + numeroConta + " e seu saldo " + saldo + " já está disponível para saque.");

    }
}

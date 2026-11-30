package Listade50exercciosdeJava;
import java.util.Scanner;

public class Exercicio28 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Saldo da conta: ");
        double saldoConta = scanner.nextDouble();
        System.out.print("Valor do saque: ");
        double saque = scanner.nextDouble();
        if (saque <= saldoConta) {
            System.out.printf("Saque realizado com sucesso. Saldo restante: R$ %.2f%n", (saldoConta - saque));
        } else {
            System.out.println("Saldo insuficiente.");
        }
        scanner.close();
    }
}
package Listade50exercciosdeJava;

import java.util.Scanner;

public class Exercicio23 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Saldo do cliente: ");
        double saldoCli = scanner.nextDouble();
        System.out.print("Valor do produto: ");
        double valorProd = scanner.nextDouble();
        if (saldoCli >= valorProd) {
            System.out.println("Compra aprovada.");
        } else {
            System.out.println("Saldo insuficiente.");
        }
        scanner.close();
    }
}
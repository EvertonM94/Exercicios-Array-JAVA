package Listade50exercciosdeJava;

import java.util.Scanner;

public class Exercicio17 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Valor da compra: ");
        double valorCompra = scanner.nextDouble();
        if (valorCompra >= 100) {
            System.out.println("Cliente ganhou desconto.");
        }
        scanner.close();
    }
}

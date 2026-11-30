package Listade50exercciosdeJava;

import java.util.Scanner;

public class Exercicio26 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Valor da compra: ");
        double vCompra = scanner.nextDouble();
        if (vCompra >= 150) {
            System.out.println("Frete grátis.");
        } else {
            System.out.println("Frete de R$ 20,00.");
        }
        scanner.close();
    }
}
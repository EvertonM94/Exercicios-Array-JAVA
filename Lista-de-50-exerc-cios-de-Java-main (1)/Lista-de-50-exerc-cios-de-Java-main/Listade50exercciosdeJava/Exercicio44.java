package Listade50exercciosdeJava;

import java.util.Scanner;

public class Exercicio44 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Valor da compra: ");
        double valorCo = scanner.nextDouble();
        double frete = valorCo >= 150 ? 0 : 20;
        System.out.println("Frete: R$ " + frete);
        scanner.close();
    }
}
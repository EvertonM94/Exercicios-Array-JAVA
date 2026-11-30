package Listade50exercciosdeJava;

import java.util.Scanner;

public class Exercicio49 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("1: gasolina (5.80), 2: etanol (4.20), 3: diesel (6.00) -> Opção: ");
        int comb = scanner.nextInt();
        System.out.print("Litros: ");
        double litros = scanner.nextDouble();
        double pLitro = switch (comb) {
            case 1 -> 5.80;
            case 2 -> 4.20;
            case 3 -> 6.00;
            default -> 0.0;
        };
        System.out.printf("Total a pagar: R$ %.2f%n", (pLitro * litros));
        scanner.close();
    }
}
package Listade50exercciosdeJava;

import java.util.Scanner;

public class Exercicio29 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Valor da compra: ");
        double valC = scanner.nextDouble();
        if (valC >= 200) {
            valC = valC * 0.9;
        }
        System.out.printf("Valor final da compra: R$ %.2f%n", valC);
        scanner.close();
    }
}
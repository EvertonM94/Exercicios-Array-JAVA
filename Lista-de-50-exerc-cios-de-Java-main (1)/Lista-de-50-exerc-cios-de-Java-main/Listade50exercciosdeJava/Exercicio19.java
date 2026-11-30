package Listade50exercciosdeJava;

import java.util.Scanner;

public class Exercicio19 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite um número: ");
        double num = scanner.nextDouble();
        if (num < 0) {
            System.out.println("Número negativo.");
        }
        scanner.close();
    }
}
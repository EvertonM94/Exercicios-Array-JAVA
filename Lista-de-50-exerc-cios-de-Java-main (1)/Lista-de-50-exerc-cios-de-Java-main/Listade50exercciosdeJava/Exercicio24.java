package Listade50exercciosdeJava;

import java.util.Scanner;

public class Exercicio24 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite um número inteiro: ");
        int inteiro = scanner.nextInt();
        if (inteiro % 2 == 0) {
            System.out.println("Par");
        } else {
            System.out.println("Ímpar");
        }
        scanner.close();
    }
}
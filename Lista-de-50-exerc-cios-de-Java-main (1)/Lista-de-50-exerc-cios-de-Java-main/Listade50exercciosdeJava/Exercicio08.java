package Listade50exercciosdeJava;

import java.util.Scanner;

public class Exercicio08 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite um número: ");
        double numero = scanner.nextDouble();
        System.out.println("O dobro é " + (numero * 2) + " e a metade é " + (numero / 2) + ".");
        scanner.close();
    }
}

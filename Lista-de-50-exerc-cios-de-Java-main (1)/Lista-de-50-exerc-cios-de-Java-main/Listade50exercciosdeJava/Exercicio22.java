package Listade50exercciosdeJava;

import java.util.Scanner;

public class Exercicio22 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nota final: ");
        double notaF = scanner.nextDouble();
        if (notaF >= 7) {
            System.out.println("Aprovado.");
        } else {
            System.out.println("Reprovado.");
        }
        scanner.close();
    }
}
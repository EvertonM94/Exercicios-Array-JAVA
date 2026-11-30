package Listade50exercciosdeJava;

import java.util.Scanner;

public class Exercicio12 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nota do aluno: ");
        double notaA = scanner.nextDouble();
        if (notaA >= 7) {
            System.out.println("Aluno aprovado.");
        }
        scanner.close();
    }
}
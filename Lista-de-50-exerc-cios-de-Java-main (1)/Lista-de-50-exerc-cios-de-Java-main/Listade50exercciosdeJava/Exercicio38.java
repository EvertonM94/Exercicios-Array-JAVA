package Listade50exercciosdeJava;

import java.util.Scanner;

public class Exercicio38 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nota: ");
        double notaAlu = scanner.nextDouble();
        System.out.print("Presença (%): ");
        double presAlu = scanner.nextDouble();
        if (notaAlu >= 7 && presAlu >= 75) System.out.println("aprovado");
        else if (notaAlu >= 5) System.out.println("recuperação");
        else System.out.println("reprovado");
        scanner.close();
    }
}
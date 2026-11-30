package Listade50exercciosdeJava;

import java.util.Scanner;

public class Exercicio32 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nota: ");
        double nAl = scanner.nextDouble();
        if (nAl >= 9) System.out.println("excelente");
        else if (nAl >= 7) System.out.println("bom");
        else if (nAl >= 5) System.out.println("recuperação");
        else System.out.println("reprovado");
        scanner.close();
    }
}
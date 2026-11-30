package Listade50exercciosdeJava;

import java.util.Scanner;

public class Exercicio43 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Número: ");
        int numT = scanner.nextInt();
        System.out.println(numT % 2 == 0 ? "Par" : "Ímpar");
        scanner.close();
    }
}

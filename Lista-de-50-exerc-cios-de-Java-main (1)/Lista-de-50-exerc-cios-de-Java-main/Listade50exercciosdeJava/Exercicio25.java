package Listade50exercciosdeJava;

import java.util.Scanner;

public class Exercicio25 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Sua idade: ");
        int idadeDir = scanner.nextInt();
        System.out.print("Tem CNH? (true/false): ");
        boolean temCnh = scanner.nextBoolean();
        if (idadeDir >= 18 && temCnh) {
            System.out.println("Pode dirigir.");
        } else {
            System.out.println("Não pode dirigir.");
        }
        scanner.close();
    }
}
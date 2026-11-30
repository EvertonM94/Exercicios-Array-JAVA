package Listade50exercciosdeJava;

import java.util.Scanner;

public class Exercicio11 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite sua idade: ");
        int idadeEvento = scanner.nextInt();
        if (idadeEvento >= 18) {
            System.out.println("Entrada permitida.");
        }
        scanner.close();
    }
}
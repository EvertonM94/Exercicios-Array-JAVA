package Listade50exercciosdeJava;

import java.util.Scanner;

public class Exercicio40 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Total gasto no mês: ");
        double gasto = scanner.nextDouble();
        if (gasto <= 100) System.out.println("cliente comum");
        else if (gasto <= 500) System.out.println("cliente bronze");
        else if (gasto <= 1000) System.out.println("cliente prata");
        else System.out.println("cliente ouro");
        scanner.close();
    }
}
package Listade50exercciosdeJava;

import java.util.Scanner;

public class Exercicio33 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Salário: ");
        double sal = scanner.nextDouble();
        if (sal <= 1500) System.out.println("salário baixo");
        else if (sal <= 3000) System.out.println("salário médio");
        else if (sal <= 7000) System.out.println("salário bom");
        else System.out.println("salário alto");
        scanner.close();
    }
}
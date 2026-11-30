package Listade50exercciosdeJava;

import java.util.Scanner;

public class Exercicio45 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Salário: ");
        double salF = scanner.nextDouble();
        double bonus = salF < 3000 ? 500 : 200;
        System.out.printf("Salário: R$ %.2f | Bônus: R$ %.2f | Total: R$ %.2f%n", salF, bonus, (salF + bonus));
        scanner.close();
    }
}
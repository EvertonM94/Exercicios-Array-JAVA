package Listade50exercciosdeJava;

import java.util.Scanner;

public class Exercicio10 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nome do funcionário: ");
        String nomeFunc = scanner.nextLine();
        System.out.print("Cargo: ");
        String cargo = scanner.nextLine();
        System.out.print("Salário: ");
        double salario = scanner.nextDouble();
        System.out.print("Está ativo? (true/false): ");
        boolean ativo = scanner.nextBoolean();
        System.out.println("Funcionário: " + nomeFunc + " | Cargo: " + cargo + " | Salário: R$ " + salario + " | Ativo: " + ativo);
        scanner.close();
    }
}
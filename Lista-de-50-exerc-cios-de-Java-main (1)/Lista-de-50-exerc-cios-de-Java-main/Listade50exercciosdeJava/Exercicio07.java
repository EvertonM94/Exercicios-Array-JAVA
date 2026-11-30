package Listade50exercciosdeJava;

import java.util.Scanner;

public class Exercicio07 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Quanto você ganha por hora? ");
        double valorHora = scanner.nextDouble();
        System.out.print("Quantas horas trabalhou no mês? ");
        double horasMes = scanner.nextDouble();
        double salarioBruto = valorHora * horasMes;
        System.out.printf("Seu salário bruto é R$ %.2f.%n", salarioBruto);
        scanner.close();
    }
}
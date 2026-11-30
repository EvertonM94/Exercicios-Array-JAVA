package Listade50exercciosdeJava;

import java.util.Scanner;

public class Exercicio48 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Número 1: ");
        double n1C = scanner.nextDouble();
        System.out.print("Número 2: ");
        double n2C = scanner.nextDouble();
        System.out.print("1: soma, 2: subtracao, 3: multiplicacao, 4: divisao -> Opção: ");
        int op = scanner.nextInt();
        switch (op) {
            case 1 -> System.out.println("Resultado: " + (n1C + n2C));
            case 2 -> System.out.println("Resultado: " + (n1C - n2C));
            case 3 -> System.out.println("Resultado: " + (n1C * n2C));
            case 4 -> {
                if (n2C != 0) System.out.println("Resultado: " + (n1C / n2C));
                else System.out.println("Erro: divisão por zero");
            }
            default -> System.out.println("Opção inválida");
        }
        scanner.close();
    }
}
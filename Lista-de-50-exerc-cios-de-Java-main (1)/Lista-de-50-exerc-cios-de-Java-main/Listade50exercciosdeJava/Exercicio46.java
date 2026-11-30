package Listade50exercciosdeJava;

import java.util.Scanner;

public class Exercicio46 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Número de 1 a 7: ");
        int dia = scanner.nextInt();
        switch (dia) {
            case 1 -> System.out.println("domingo");
            case 2 -> System.out.println("segunda-feira");
            case 3 -> System.out.println("terça-feira");
            case 4 -> System.out.println("quarta-feira");
            case 5 -> System.out.println("quinta-feira");
            case 6 -> System.out.println("sexta-feira");
            case 7 -> System.out.println("sábado");
            default -> System.out.println("Dia inválido.");
        }
        scanner.close();
    }
}

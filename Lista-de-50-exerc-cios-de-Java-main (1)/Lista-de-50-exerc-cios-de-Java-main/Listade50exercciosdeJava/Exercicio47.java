package Listade50exercciosdeJava;

import java.util.Scanner;

public class Exercicio47 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("1: hambúrguer (25), 2: pizza (40), 3: salada (18), 4: refrigerante (8)");
        System.out.print("Opção: ");
        int opcaoLanche = scanner.nextInt();
        System.out.print("Quantidade: ");
        int qtdLanche = scanner.nextInt();
        double precoLanche = switch (opcaoLanche) {
            case 1 -> 25.0;
            case 2 -> 40.0;
            case 3 -> 18.0;
            case 4 -> 8.0;
            default -> 0.0;
        };
        System.out.printf("Total: R$ %.2f%n", (precoLanche * qtdLanche));
        scanner.close();
    }
}
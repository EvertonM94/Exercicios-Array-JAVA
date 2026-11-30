package Listade50exercciosdeJava;

import java.util.Scanner;

public class Exercicio04 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nome do produto: ");
        String produto = scanner.nextLine();
        System.out.print("Valor unitário: ");
        double valorUnitario = scanner.nextDouble();
        System.out.print("Quantidade comprada: ");
        int qtd = scanner.nextInt();
        double totalCompra = valorUnitario * qtd;
        System.out.printf("O valor total da compra de %s é R$ %.2f.%n", produto, totalCompra);
        scanner.close();
    }
}

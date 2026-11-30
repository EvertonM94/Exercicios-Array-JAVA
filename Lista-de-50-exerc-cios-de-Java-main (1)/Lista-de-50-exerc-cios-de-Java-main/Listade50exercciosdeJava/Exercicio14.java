package Listade50exercciosdeJava;

import java.util.Scanner;

public class Exercicio14 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Quantidade no estoque: ");
        int estoque = scanner.nextInt();
        if (estoque > 0) {
            System.out.println("Produto disponível para venda.");
        }
        scanner.close();
    }
}
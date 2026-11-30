package Listade50exercciosdeJava;

import java.util.Scanner;

public class Exercicio41 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Idade: ");
        int idadeT = scanner.nextInt();
        String msg = idadeT >= 18 ? "Maior de idade" : "Menor de idade";
        System.out.println(msg);
        scanner.close();
    }
}

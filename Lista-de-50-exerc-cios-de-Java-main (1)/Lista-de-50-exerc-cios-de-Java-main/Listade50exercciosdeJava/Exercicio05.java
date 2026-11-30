package Listade50exercciosdeJava;

import java.util.Scanner;

public class Exercicio05 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite a primeira nota: ");
        double n1 = scanner.nextDouble();
        System.out.print("Digite a segunda nota: ");
        double n2 = scanner.nextDouble();
        System.out.print("Digite a terceira nota: ");
        double n3 = scanner.nextDouble();
        double media = (n1 + n2 + n3) / 3;
        System.out.printf("A média final é %.2f.%n", media);
        scanner.close();
    }
}

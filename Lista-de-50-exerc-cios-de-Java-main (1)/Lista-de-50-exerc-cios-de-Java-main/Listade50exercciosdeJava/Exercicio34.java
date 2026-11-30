package Listade50exercciosdeJava;

import java.util.Scanner;

public class Exercicio34 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Temperatura: ");
        double t = scanner.nextDouble();
        if (t < 15) System.out.println("frio");
        else if (t <= 25) System.out.println("agradável");
        else if (t <= 35) System.out.println("quente");
        else System.out.println("muito quente");
        scanner.close();
    }
}
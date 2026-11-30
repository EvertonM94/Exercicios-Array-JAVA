package Listade50exercciosdeJava;
import java.util.Scanner;

public class Exercicio18 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Porcentagem de presença: ");
        double presenca = scanner.nextDouble();
        if (presenca >= 75) {
            System.out.println("Presença suficiente.");
        }
        scanner.close();
    }
}
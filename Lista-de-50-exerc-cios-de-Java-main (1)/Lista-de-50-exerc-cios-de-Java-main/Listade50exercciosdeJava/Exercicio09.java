package Listade50exercciosdeJava;

import java.util.Scanner;

public class Exercicio09 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Temperatura em Celsius: ");
        double celsius = scanner.nextDouble();
        double fahrenheit = (celsius * 9 / 5) + 32;
        System.out.printf("%.1f°C equivalem a %.1f°F.%n", celsius, fahrenheit);
        scanner.close();
    }
}

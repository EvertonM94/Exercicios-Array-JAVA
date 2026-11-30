package Listade50exercciosdeJava;

import java.util.Scanner;

public class Exercicio36 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Peso (kg): ");
        double peso = scanner.nextDouble();
        System.out.print("Altura (m): ");
        double altura = scanner.nextDouble();
        double imc = peso / (altura * altura);
        if (imc < 18.5) System.out.println("abaixo do peso");
        else if (imc < 25) System.out.println("peso normal");
        else if (imc < 30) System.out.println("sobrepeso");
        else System.out.println("obesidade");
        scanner.close();
    }
}
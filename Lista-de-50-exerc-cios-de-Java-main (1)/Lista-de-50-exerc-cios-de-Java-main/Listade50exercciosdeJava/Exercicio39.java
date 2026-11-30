package Listade50exercciosdeJava;

import java.util.Scanner;

public class Exercicio39 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Idade do atleta: ");
        int idAtleta = scanner.nextInt();
        if (idAtleta <= 10) System.out.println("infantil");
        else if (idAtleta <= 15) System.out.println("juvenil");
        else if (idAtleta <= 20) System.out.println("júnior");
        else if (idAtleta <= 35) System.out.println("profissional");
        else System.out.println("sênior");
        scanner.close();
    }
}
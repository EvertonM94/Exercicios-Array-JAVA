package Listade50exercciosdeJava;

import java.util.Scanner;

public class Exercicio35 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("XP: ");
        int xp = scanner.nextInt();
        if (xp < 1000) System.out.println("iniciante");
        else if (xp < 5000) System.out.println("intermediário");
        else if (xp < 10000) System.out.println("avançado");
        else System.out.println("lendário");
        scanner.close();
    }
}
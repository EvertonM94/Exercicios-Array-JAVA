package Listade50exercciosdeJava;
import java.util.Scanner;

public class Exercicio42 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nota: ");
        double notaT = scanner.nextDouble();
        System.out.println(notaT >= 7 ? "aprovado" : "reprovado");
        scanner.close();
    }
}
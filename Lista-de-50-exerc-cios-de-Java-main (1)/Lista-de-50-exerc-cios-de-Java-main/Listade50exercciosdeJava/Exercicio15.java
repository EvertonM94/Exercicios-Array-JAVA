package Listade50exercciosdeJava;
import java.util.Scanner;

public class Exercicio15 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Temperatura atual: ");
        double tempAtual = scanner.nextDouble();
        if (tempAtual > 30) {
            System.out.println("Está muito quente hoje.");
        }
        scanner.close();
    }
}

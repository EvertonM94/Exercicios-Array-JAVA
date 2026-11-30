package Listade50exercciosdeJava;
import java.util.Scanner;

public class Exercicio37 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Valor da compra: ");
        double original = scanner.nextDouble();
        double desc = 0;
        if (original > 500) desc = 0.15;
        else if (original > 300) desc = 0.10;
        else if (original > 100) desc = 0.05;
        double valorDesc = original * desc;
        double finalC = original - valorDesc;
        System.out.printf("Original: R$ %.2f | Desconto: R$ %.2f | Final: R$ %.2f%n", original, valorDesc, finalC);
        scanner.close();
    }
}

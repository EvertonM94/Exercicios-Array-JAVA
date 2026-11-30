package Listade50exercciosdeJava;

import java.util.Scanner;

public class Exercicio50 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("1: básico (29.90), 2: intermediário (59.90), 3: premium (99.90) -> Plano: ");
        int plano = scanner.nextInt();
        System.out.print("Quantidade de meses: ");
        int meses = scanner.nextInt();
        String nomePlano = "";
        double valorM = 0;
        switch (plano) {
            case 1 -> { nomePlano = "Básico"; valorM = 29.90; }
            case 2 -> { nomePlano = "Intermediário"; valorM = 59.90; }
            case 3 -> { nomePlano = "Premium"; valorM = 99.90; }
        }
        double semDesc = valorM * meses;
        double descPlano = meses >= 12 ? semDesc * 0.10 : 0;
        double finalPlano = semDesc - descPlano;
        System.out.printf("Plano: %s | Mensal: R$ %.2f | Meses: %d | Sem Desconto: R$ %.2f | Desconto: R$ %.2f | Final: R$ %.2f%n",
                nomePlano, valorM, meses, semDesc, descPlano, finalPlano);
        scanner.close();
    }
}
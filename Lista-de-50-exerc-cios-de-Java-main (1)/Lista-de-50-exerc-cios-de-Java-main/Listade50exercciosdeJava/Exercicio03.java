package Listade50exercciosdeJava;


import java.time.LocalDate;
import java.util.Scanner;

    public class Exercicio03 {
        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);
            System.out.print("Digite o ano de seu nascimento: ");
            int anoNasc = scanner.nextInt();
            int anoAtual = LocalDate.now().getYear();
            int idadeAprox = anoAtual - anoNasc;
            System.out.println("Sua idade aproximada é " + idadeAprox + " anos.");
            scanner.close();
        }
    }


package Listade50exercciosdeJava;

import java.util.Scanner;

public class Exercicio02 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nome do aluno: ");
        String aluno = scanner.nextLine();
        System.out.print("Idade do aluno: ");
        int idadeAluno = scanner.nextInt();
        System.out.print("Nota final: ");
        double notaFinal = scanner.nextDouble();
        System.out.println("O aluno " + aluno + ", de " + idadeAluno + " anos, obteve a nota final " + notaFinal + ".");
        scanner.close();
    }
}
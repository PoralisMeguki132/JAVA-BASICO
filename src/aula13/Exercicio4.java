package aula13;

import java.util.Scanner;

public class Exercicio4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        float nota1 = capturarNota(scanner, "primeira");
        float nota2 = capturarNota(scanner, "segunda");
        float nota3 = capturarNota(scanner, "terceira");
        float nota4 = capturarNota(scanner, "quarta");

        // float notaFinal = (nota1 + nota2 + nota3 + nota4) / 4;
        float notaTotal = nota1 + nota2 + nota3 + nota4;
        float notaFinal = notaTotal / 4;
        System.out.println("A nota final é: " + notaFinal);
    }

    static float capturarNota (Scanner scanner, String ordinal){
        System.out.println("Escreva a " + ordinal + "nota:");
        float nota = scanner.nextFloat();
        return nota;
    }
}

package aula13;

import java.util.Scanner;

public class Exercicio2 {
    public static void main(String[] args){
        String numero;

        Scanner scanner = new Scanner(System.in);

        System.out.println("Olá");
        System.out.println("Informe um numero");

        numero = scanner.nextLine();

        System.out.print("O numero informado foi " + numero);
    }
}

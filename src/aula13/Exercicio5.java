package aula13;

import java.util.Scanner;

public class Exercicio5 {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);
        System.out.println("Escreva quantos metros:");
        float metros = scanner.nextFloat();


        float centimetros = metros * 100;
        System.out.println("Os metros em centimetros foram de: " + centimetros + "Centimetros");
    }
}

package aula13;

import java.util.Scanner;

public class Exercicio13 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        // A fazer: melhor e colocar validação
        System.out.println("Informe o seu gênero (m/f)");
        String sexo = scanner.nextLine();

        System.out.println("Informe sua altura:");
        float altura = scanner.nextFloat();

        double pesoIdeal;
        if (sexo.equals("m")){
            pesoIdeal = 72.7 * altura - 58;
            //pesoIdeal = 72.7f * altura - 58;
        } else {
            pesoIdeal = 62.1 * altura - 44;
            //pesoIdeal = 62.1f * altura - 44;

        }

        System.out.println("Seus peso ideal é: " + pesoIdeal);

        System.out.println("Agora informe o seu peso:");
        float peso = scanner.nextFloat();

        if (peso == pesoIdeal){
            System.out.println("Você está dentro do seu peso ideal!");
        } else if (peso < pesoIdeal) {
            System.out.println("Você está abaixo do seu peso ideal");
        } else {
            System.out.println("Você está acima do seu peso ideal");
        }
    }
}

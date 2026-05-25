package exercicio4;
//Exercício 4 - Controle de temperaturas
//     Solicite temperaturas em graus Celsius até o usuário digitar "sair";
//     Converta as temperaturas da lista em graus Celsius para uma nova lista de temperaturas em graus Fahrenheit;
//     Calcule e exiba as médias de ambas as temperaturas.

import java.util.Scanner;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Double> celsius = new ArrayList<>();
        ArrayList<Double> fahrenheit = new ArrayList<>();

        double somaCelsius = 0;
        double somaFahrenheit = 0;

        System.out.println("--------- Controle de Temperaturas ---------");

        while (true) {
            System.out.print("Digite a temperatura em ºC (ou 'sair' para encerrar): ");
            String entrada = scanner.nextLine();
            //Fiz com String para dar a opção"sair"

            if (entrada.equalsIgnoreCase("sair")) {
                break;
            }

            //e aqui eu converto para numero
            double tempC = Double.parseDouble(entrada);
            celsius.add(tempC);
            somaCelsius += tempC;

            double tempF = (tempC * 1.8) + 32;
            fahrenheit.add(tempF);
            somaFahrenheit += tempF;
        }

        if (!celsius.isEmpty()) {
            double mediaCelsius = somaCelsius / celsius.size();
            double mediaFahrenheit = somaFahrenheit / fahrenheit.size();

            System.out.println("\n--- Resumo das Temperaturas ---");
            System.out.println("Lista Celsius: " + celsius);
            System.out.println("Média Celsius: " + mediaCelsius + " ºC");

            System.out.println("Lista Fahrenheit: " + fahrenheit);
            System.out.println("Média Fahrenheit: " + mediaFahrenheit + " ºF");
        } else {
            System.out.println("\nNenhuma temperatura foi cadastrada.");
        }
    }
}
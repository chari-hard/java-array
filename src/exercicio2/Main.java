package exercicio2;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double[] precos = new double[5];
        double maior = 0;
        double menor = 0;

        System.out.println("--------- Controle de Preços ---------");

        for (int i = 0; i < precos.length; i++) {
            System.out.print("Informe o preço " + (i + 1) + ": R$ ");
            precos[i] = scanner.nextDouble();

            if (i == 0) {
                maior = precos[i];
                menor = precos[i];
                //só pra definir o primeiro número como o maior e o menor ao mesmo tempo

            } else {
                if (precos[i] > maior) {
                    maior = precos[i];
                }
                if (precos[i] < menor) {
                    menor = precos[i];
                }
            }
        }
            //pensei em fazer com Arrays.sort mas eu gosto muito de if e else
        System.out.println("\n--- Resultados ---");
        System.out.println("Maior preço: R$ " + maior);
        System.out.println("Menor preço: R$ " + menor);
    }
}
package exercicio1;
//Exercício 1 — Lista de convidados
//Crie um programa que:
//     Cadastre 5 convidados;
//     Exiba todos os convidados;
//     Informe quantos convidados existem.

//NOTA IMPORTANTE: para dar um pouco mais de emoção, adicionei a funcionalidade de registrar até 5 e não 5 obrigatóriamente.

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("---------Cadastro de convidados---------");

        String[] convidados = new String[5];
        int totalDeConvidadosSeiLakk = 0;

        for (int i = 0; i < convidados.length; i++) {
            System.out.println("Informe o convidado " + (i+1) + "(escrevar sair para encerrar)");
            convidados[i] = scanner.nextLine();

            totalDeConvidadosSeiLakk++;

            if (convidados[i].equals("sair")) {
                convidados[i] = null;
                totalDeConvidadosSeiLakk = totalDeConvidadosSeiLakk - 1;
                break;
            }
        }

        System.out.println("Número de convidados registrados: " + totalDeConvidadosSeiLakk);

        for (int i = 0; i < totalDeConvidadosSeiLakk; i++) {
            System.out.println((i+1) + "o" + " - " + convidados[i]);
        }

    }
}

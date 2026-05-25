package exercicio3;
//Exercício 3 — Lista de tarefas
//     Crie um programa que:
//     permita cadastrar tarefas;
//     finalize quando o usuário digitar “fim”;
//     exiba todas as tarefas.

import java.util.Scanner;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        //eu pesquisei e descobri que não é possivel criar um array sem limite, então encontrei o ArrayList que consegue fazer um array dinâmico
        ArrayList<String> tarefas = new ArrayList<>();
        String tarefa;

        System.out.println("--------- Lista de Tarefas(Otimizado) ---------");

        while(true) {

            System.out.println("--- Tarefas Cadastradas ---");
            for (int i = 0; i < tarefas.size(); i++) {
                System.out.println((i + 1) + "º - " + tarefas.get(i));
            }

            System.out.println("Deseja adicionar uma nova tarefa? Digite 'registrar' ou 'sair' para encerrar");
            String registrar = scanner.nextLine();

            if (registrar.equals("registrar")) {

                while (true) {
                    System.out.print("Digite uma tarefa (ou 'fim' para encerrar): ");
                    tarefa = scanner.nextLine();
                    if (tarefa.equals("fim")) {
                        break;
                    }

                    tarefas.add(tarefa);
                }
            } else if(registrar.equals("sair")){
                break;
            } else {
                System.out.println("Erro: Comando não encontrado!");
            }
        }
    }
}
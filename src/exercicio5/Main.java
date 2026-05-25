import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> listaDeCompras = new ArrayList<>();
        int opcao = 0;

        do {
            System.out.println("\n========= Menu Lista de Compras =========");
            System.out.println("1 - Adicionar à lista");
            System.out.println("2 - Pesquisar item");
            System.out.println("3 - Remover item");
            System.out.println("4 - Alterar item");
            System.out.println("5 - Listar produtos");
            System.out.println("6 - Sair");
            System.out.print("Escolha uma opção: ");

            opcao = Integer.parseInt(scanner.nextLine());

            switch (opcao) {
                case 1 :
                    while (true) {
                        System.out.print("Digite o produto (ou 'sair' para voltar): ");
                        String produto = scanner.nextLine();
                        if (produto.equalsIgnoreCase("sair")) {
                            break;
                        }
                        listaDeCompras.add(produto);
                        System.out.println("Produto adicionado!");
                    }
                    break;
                case 2 :
                    System.out.print("Digite o produto para pesquisar: ");
                    String pesquisa = scanner.nextLine();
                    if (listaDeCompras.contains(pesquisa)) {
                        System.out.println("Produto encontrado na lista!");
                    } else {
                        System.out.println("Produto não encontrado.");
                    }
                    break;
                case 3 :
                    System.out.print("Digite o produto que deseja remover: ");
                    String remover = scanner.nextLine();
                    if (listaDeCompras.remove(remover)) {
                        System.out.println("Produto removido com sucesso.");
                    } else {
                        System.out.println("Produto não encontrado.");
                    }
                    break;
                case 4 :
                    System.out.print("Qual produto você quer alterar? ");
                    String antigo = scanner.nextLine();
                    int index = listaDeCompras.indexOf(antigo);

                    if (index != -1) {
                        System.out.print("Digite o novo nome para o produto: ");
                        String novo = scanner.nextLine();
                        listaDeCompras.set(index, novo);
                        System.out.println("Produto alterado com sucesso!");
                    } else {
                        System.out.println("Produto não encontrado.");
                    }
                    break;
                case 5 :
                    if (listaDeCompras.isEmpty()) {
                        System.out.println("Lista vazia.");
                    } else {
                        System.out.println("\n--- Produtos Cadastrados ---");
                        for (int i = 0; i < listaDeCompras.size(); i++) {
                            System.out.println((i + 1) + ". " + listaDeCompras.get(i));
                        }
                    }
                    break;
                case 6 :
                    System.out.println("Programa encerrado com sucesso!");
                    break;
                default :
                    System.out.println("Opção inválida! Tente números de 1 a 6.");
            }
        } while (opcao != 6);

        scanner.close();
    }
}
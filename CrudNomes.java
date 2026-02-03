import java.util.ArrayList;
import java.util.Scanner;

public class CrudNomes {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> nomes = new ArrayList<>();

        int opcao = 0;

        while (opcao != 5) {
            System.out.println("\n=== MENU ===");
            System.out.println("1 - Cadastrar nome");
            System.out.println("2 - Listar nomes cadastrados");
            System.out.println("3 - Atualizar um nome existente");
            System.out.println("4 - Remover um nome");
            System.out.println("5 - Sair do sistema");
            System.out.print("Escolha uma opção: ");

            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1:
                    System.out.print("digite o nome para cadastrar: ");
                    String nome = scanner.nextLine();
                    nomes.add(nome);
                    System.out.println("nome cadastrado com sucesso!");
                    break;

                case 2:
                    System.out.println("\nnomes cadastrados:");
                    if (nomes.size() == 0) {
                        System.out.println("nenhum nome cadastrado.");
                    } else {
                        for (int i = 0; i < nomes.size(); i++) {
                            System.out.println(i + " - " + nomes.get(i));
                        }
                    }
                    break;

                case 3:
                    System.out.print("digite o índice do nome para atualizar: ");
                    int indiceAtualizar = scanner.nextInt();
                    scanner.nextLine();

                    if (indiceAtualizar >= 0 && indiceAtualizar < nomes.size()) {
                        System.out.print("digite o novo nome: ");
                        String novoNome = scanner.nextLine();
                        nomes.set(indiceAtualizar, novoNome);
                        System.out.println("nome atualizado!");
                    } else {
                        System.out.println("Índice inválido!");
                    }
                    break;

                case 4:
                    System.out.print("digite o índice do nome para remover: ");
                    int indiceRemover = scanner.nextInt();

                    if (indiceRemover >= 0 && indiceRemover < nomes.size()) {
                        nomes.remove(indiceRemover);
                        System.out.println("nome removido!");
                    } else {
                        System.out.println("Índice inválido!");
                    }
                    break;

                case 5:
                    System.out.println("saindo do sistema...");
                    break;

                default:
                    System.out.println("opção inválida!");
            }
        }

        scanner.close();
    }
}

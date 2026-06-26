import java.util.ArrayList;
import java.util.Scanner;

public class CadastroContatos {
    public static void main(String[] args) {

        Scanner inUser = new Scanner(System.in);
        ArrayList<String> listaContatos = new ArrayList<>();

        int opcao = 0;
        String novoContato;

        do {
            System.out.println("""
                    Cadastro de Contatos

                    1 - Adicionar contato
                    2 - Buscar contato
                    3 - Sair
                    """);

            opcao = inUser.nextInt();
            inUser.nextLine();

            switch (opcao) {

                case 1 -> {
                    System.out.println("Digite o nome do contato:");
                    novoContato = inUser.nextLine();
                    listaContatos.add(novoContato);
                }

                case 2 -> {
                    System.out.println("Digite o nome que deseja buscar:");
                    String buscar = inUser.nextLine();

                    if (listaContatos.contains(buscar)) {
                        System.out.println("O contato está na lista.");
                    } else {
                        System.out.println("O contato não está na lista.");
                    }
                }

                case 3 -> {
                    System.out.println("Encerrando o programa...");
                }

                default -> {
                    System.out.println("Opção inválida!");
                }
            }

        } while (opcao != 3);

        inUser.close();
    }
}
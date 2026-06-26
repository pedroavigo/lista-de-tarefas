import java.util.ArrayList;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {

        Scanner inUser = new Scanner(System.in);
        ArrayList<String> listaTarefas = new ArrayList<>();

        int opcaoLista = 0;
        int opcao = 0;
        String novaTarefa;

        do {
            try {
                System.out.println("""
                Bem-vindo ao programa de Lista de Tarefas

                Escolha a opção desejada:

                1 - Criar nova lista de tarefas
                2 - Sair
                """);

                opcaoLista = inUser.nextInt();
                inUser.nextLine();

                switch (opcaoLista) {

                    case 1 -> {
                        System.out.println("Lista criada com sucesso!");

                        do {
                            System.out.println("""
                            
                            Escolha a opção desejada:

                            1 - Adicionar tarefa
                            2 - Ver sua lista
                            3 - Deletar um item da lista
                            4 - Sair da lista
                            
                            """);

                            opcao = inUser.nextInt();
                            inUser.nextLine();

                            switch (opcao) {

                                case 1 -> {
                                    System.out.println("Digite a nova tarefa:");
                                    novaTarefa = inUser.nextLine();
                                    listaTarefas.add(novaTarefa);
                                }

                                case 2 -> {
                                    System.out.println("\nLista de tarefas:");
                                    for (String tarefa : listaTarefas) {
                                        System.out.println("- " + tarefa);
                                    }
                                }

                                case 3 -> {
                                    System.out.println("Digite o nome da tarefa que deseja remover:");
                                    String remover = inUser.nextLine();

                                    if (listaTarefas.remove(remover)) {
                                        System.out.println("Tarefa removida com sucesso!");
                                    } else {
                                        System.out.println("Tarefa não encontrada.");
                                    }
                                }

                                case 4 -> {
                                    System.out.println("Saindo da lista...");
                                }

                                default -> {
                                    System.out.println("Opção inválida!");
                                }
                            }

                        } while (opcao != 4);
                    }

                    case 2 -> System.out.println("Obrigado por usar o sistema!");

                    default -> System.out.println("Opção inválida!");
                }

            } catch (Exception erro) {
                System.out.println("Erro: entrada inválida!");
                inUser.nextLine();
                opcaoLista = 1;
            }

        } while (opcaoLista != 2);

        inUser.close();
    }
}
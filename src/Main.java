import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static ArrayList<String> tarefas = new ArrayList<>();

    public static void main(String[] args) {
    Scanner input = new Scanner(System.in);

    while (true) {
        mostrarMenu();
        int escolhaUser = input.nextInt();

        switch (escolhaUser) {
            case 1:
                adicionarTarefas(input);
                System.out.println();
                break;
            case 2:
                listarTarefas();
                System.out.println();
                break;
            case 3:
                removerTarefa(input);
                System.out.println();
                break;
            case 4:
                System.out.println("Saindo...");
                System.out.println();
                input.close();
                return;

            default:
                System.out.println("Opção Inválida");
        }
    }





    }


    public static void adicionarTarefas(Scanner input) {
        input.nextLine();
        System.out.println("Digite a Tarefa: ");
        String tarefa = input.nextLine();
        tarefas.add(tarefa);
        System.out.println("Tarefa Adicionada!");

    }
    public static void listarTarefas() {
        if (tarefas.isEmpty()) {
            System.out.println("Nenhuma Tarefa Adicionada.");
            return;
        }
        for (int i = 0; i < tarefas.size() ; i++) {
            System.out.println((i + 1) + " - " + tarefas.get(i));
        }
    }
    public static void removerTarefa(Scanner input) {
        listarTarefas();
        System.out.println("Digite o número da tarefa para remover");
        int index = input.nextInt();

        if(index < 1 || index > tarefas.size()) {
            System.out.println("Número Inválido");
        } else {
            tarefas.remove(index - 1);
            System.out.println("Tarefa removida!");
        }
    }
    public static void mostrarMenu() {
        System.out.println("==== LISTA DE TAREFAS ====");
        System.out.println("1 - Adicionar Tarefas");
        System.out.println("2 - Listar Tarefas");
        System.out.println("3 - Remover Tarefas");
        System.out.println("4 - Sair");
    }
}

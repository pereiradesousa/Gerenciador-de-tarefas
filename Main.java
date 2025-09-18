import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        TaskManager manager = new TaskManager();
        Scanner scanner = new Scanner(System.in);
        String option;

        System.out.println("=== Gerenciador de Tarefas ===");

        do {
            System.out.println("\nEscolha uma opção:");
            System.out.println("1. Adicionar tarefa");
            System.out.println("2. Listar tarefas");
            System.out.println("3. Concluir tarefa");
            System.out.println("4. Remover tarefa");
            System.out.println("0. Sair");

            option = scanner.nextLine();

            switch (option) {
                case "1":
                    System.out.print("Digite a descrição da tarefa: ");
                    String title = scanner.nextLine();
                    manager.addTask(title);
                    break;
                case "2":
                    manager.listTasks();
                    break;
                case "3":
                    System.out.print("Número da tarefa a concluir: ");
                    int completeIndex = Integer.parseInt(scanner.nextLine()) - 1;
                    manager.completeTask(completeIndex);
                    break;
                case "4":
                    System.out.print("Número da tarefa a remover: ");
                    int removeIndex = Integer.parseInt(scanner.nextLine()) - 1;
                    manager.removeTask(removeIndex);
                    break;
                case "0":
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção inválida.");
            }

        } while (!option.equals("0"));

        scanner.close();
    }
}
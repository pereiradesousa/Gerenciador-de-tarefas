import java.io.*;
import java.util.*;

public class TaskManager {
    private List<Task> tasks;
    private final String FILE_PATH = "data/tasks.txt";

    public TaskManager() {
        tasks = new ArrayList<>();
        loadTasks();
    }

    public void addTask(String title) {
        tasks.add(new Task(title));
        saveTasks();
    }

    public void listTasks() {
        if (tasks.isEmpty()) {
            System.out.println("Nenhuma tarefa cadastrada.");
            return;
        }

        for (int i = 0; i < tasks.size(); i++) {
            System.out.println(i + 1 + ". " + tasks.get(i));
        }
    }

    public void completeTask(int index) {
        if (isValidIndex(index)) {
            tasks.get(index).markAsCompleted();
            saveTasks();
        } else {
            System.out.println("Índice inválido.");
        }
    }

    public void removeTask(int index) {
        if (isValidIndex(index)) {
            tasks.remove(index);
            saveTasks();
        } else {
            System.out.println("Índice inválido.");
        }
    }

    private boolean isValidIndex(int index) {
        return index >= 0 && index < tasks.size();
    }

    private void loadTasks() {
        try {
            File file = new File(FILE_PATH);
            if (!file.exists()) return;

            BufferedReader reader = new BufferedReader(new FileReader(file));
            String line;

            while ((line = reader.readLine()) != null) {
                boolean completed = line.startsWith("[X]");
                String title = line.substring(4);
                Task task = new Task(title);
                if (completed) task.markAsCompleted();
                tasks.add(task);
            }

            reader.close();
        } catch (IOException e) {
            System.out.println("Erro ao carregar tarefas.");
        }
    }

    private void saveTasks() {
        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH));
            for (Task task : tasks) {
                writer.write(task.toString());
                writer.newLine();
            }
            writer.close();
        } catch (IOException e) {
            System.out.println("Erro ao salvar tarefas.");
        }
    }
}

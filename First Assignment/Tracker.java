import java.util.ArrayList;

public class Tracker {
    static ArrayList<String> tasks = new ArrayList<>();
    public static void main(String[] args) {
        System.out.println("Create- O(1)");
        addATask("Task1");
        addATask("Task2");
        addATask("Task3");
        taskCompleted("Task2");
        removeTask("Task3");
        displayTasks();
    }

    static void addATask(String task) {
        tasks.add(task);
        System.out.println("Insert- O(1)" + task);
    }

    static void taskCompleted(String task) {
        int index = tasks.indexOf(task);
        if (index != -1) {
            tasks.set(index, task + " [Completed]");
            System.out.println("Search and update- O(n)" + task);
        } else {
            System.out.println("Task not found.");
        }
    }

    static void removeTask(String task) {
        if (tasks.remove(task)) {
            System.out.println("DELETE: O(n) - Removed task: " + task);
        } else {
            System.out.println("Task not found.");
        }
    }

    static void displayTasks() {
        System.out.println("Display-O(n)");
        for (String task : tasks) {
            System.out.println(task);
        }
    }
}

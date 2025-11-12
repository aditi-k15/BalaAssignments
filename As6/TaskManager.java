package As6;

import java.util.PriorityQueue;
class Task implements Comparable<Task> {
    String name;
    int priority;
    public Task(String name, int priority) {
        this.name = name;
        this.priority = priority;
    }
    @Override
    public int compareTo(Task other) {
        return Integer.compare(this.priority, other.priority); // lower number = higher priority
    }
    @Override
    public String toString() {
        return name + " (Priority " + priority + ")";
    }
}
class TaskManager {
    private PriorityQueue<Task> tasks = new PriorityQueue<>();
    public void addTask(Task task) {
        tasks.add(task);
        System.out.println("Task added: " + task);
    }
    public void processNextTask() {
        Task next = tasks.poll();
        if (next != null) {
            System.out.println("Processing: " + next);
        } else {
            System.out.println("No tasks left!");
        }
    }
    public static void main(String[] args) {
        TaskManager manager = new TaskManager();
        manager.addTask(new Task("Fix bugs", 2));
        manager.addTask(new Task("Write report", 4));
        manager.addTask(new Task("Deploy code", 1));
        manager.addTask(new Task("Team meeting", 3));
        manager.addTask(new Task("Refactor code", 5));
        manager.processNextTask();
        manager.processNextTask();
        manager.processNextTask();
    }
}


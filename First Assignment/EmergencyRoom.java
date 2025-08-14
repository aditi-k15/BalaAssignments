import java.util.PriorityQueue;
class Patient implements Comparable<Patient> {
    String name;
    int severity;
    Patient(String name, int severity) {
        this.name = name;
        this.severity = severity;
    }
    public int compareTo(Patient other) {
        return other.severity - this.severity;
    }
    public String toString() {
        return name + " (Severity: " + severity + ")";
    }
}

public class EmergencyRoom {
    static PriorityQueue<Patient> queue = new PriorityQueue<>();
    public static void main(String[] args) {
        System.out.println("Create: O(1) ");
        addPatient("Aditi", 2);
        addPatient("Charan", 5);
        addPatient("Rheya", 3);
        displayPatients();
        nextPatient();
        displayPatients();
    }

    static void addPatient(String name, int severity) {
        queue.add(new Patient(name, severity));
        System.out.println("Insert: O(log n)" + name);

    }

    static void nextPatient() {
        Patient p = queue.poll();
        System.out.println("Delete: O(log n)" + p);
    }

    static void displayPatients() {
        System.out.println("Display- 0(n)");
        for (Patient p : queue) {
            System.out.println(p);
        }
    }
}

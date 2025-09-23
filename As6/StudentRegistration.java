package As6;

import java.util.HashMap;
import java.util.Map;
class StudentRegistration{
    private Map<String, String> students = new HashMap<>();
    public void addStudent(String id, String name) {
        if (students.containsKey(id)) {
            System.out.println("Student ID " + id + " already exists!");
        } else {
            students.put(id, name);
            System.out.println("Student added: " + name + " (ID: " + id + ")");
        }
    }
    public String findStudent(String id) {
        return students.getOrDefault(id, "Student not found");
    }
    public static void main(String[] args) {
        StudentRegistration reg = new StudentRegistration();
        reg.addStudent("S001", "Aditi");
        reg.addStudent("S002", "Chandana");
        reg.addStudent("S003", "Nanditha");
        reg.addStudent("S004", "Nidhi");
        reg.addStudent("S005", "Deepa");
        System.out.println("Find S003: " + reg.findStudent("S003"));
        System.out.println("Find S010: " + reg.findStudent("S010"));
    }
}


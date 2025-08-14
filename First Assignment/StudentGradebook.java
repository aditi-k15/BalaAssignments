import java.util.*;

public class StudentGradebook {
    static Map<String, List<Integer>> grades = new HashMap<>();
    public static void main(String[] args) {
        System.out.println("Create: O(1) ");
        addStudent("Aditi");
        addGrade("Aditi", 85);
        addGrade("Aditi", 90);
        calcAvg("Aditi");
        displayAll();
    }
    static void addStudent(String name) {
        grades.put(name, new ArrayList<>());
        System.out.println("Insert: O(1)" + name);
    }
    static void addGrade(String name, int grade) {
        List<Integer> studentGrades = grades.get(name);
        if (studentGrades != null) {
            studentGrades.add(grade);
            System.out.println("Insert: O(1) " + name);
        }
    }

    static void calcAvg(String name) {
        List<Integer> studentGrades = grades.get(name);
        if (studentGrades != null && !studentGrades.isEmpty()) {
            int sum = 0;
            for (int g : studentGrades) sum += g;
            double avg = (double) sum / studentGrades.size();
            System.out.println("Calc: O(n)"+avg);
        }
    }

    static void displayAll() {
        System.out.println("Display: O(n)");
        for (String name : grades.keySet()) {
            System.out.println(name + ": " + grades.get(name));
        }
    }
}

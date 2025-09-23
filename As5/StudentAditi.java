package As5;

import java.util.*;
class StudentNotFoundException extends Exception {
    public StudentNotFoundException(String message) {
        super(message);
    }
}
class InvalidIdException extends RuntimeException {
    public InvalidIdException(String message) {
        super(message);
    }
}
class StudentManager {
    private Map<Integer, String> students = new HashMap<>();
    public void addStudent(int id, String name) {
        if (id <= 0) {
            throw new InvalidIdException("ID must be positive");
        }
        students.put(id, name);
    }
    public String getStudent(int id) throws StudentNotFoundException {
        if (!students.containsKey(id)) {
            throw new StudentNotFoundException("Student not found with id: " + id);
        }
        return students.get(id);
    }
}

public class StudentAditi{
    public static void main(String[] args) {
        StudentManager sm = new StudentManager();
        try {
            sm.addStudent(1, "Aditi");
            sm.addStudent(2, "Chandana");
            sm.addStudent(-5, "Invalid");
        } finally {
            System.out.println("Student add operation finished.");
        }
        try {
            System.out.println(sm.getStudent(1));
            System.out.println(sm.getStudent(87));
        } catch (StudentNotFoundException | InvalidIdException e) {
            System.out.println("Error: " + e.getMessage());
        }
        throw new InvalidIdException("throw");
    }
}


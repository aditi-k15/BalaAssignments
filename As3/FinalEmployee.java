final class Employee {
    private final int id;
    private final String name;
    public Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }
    public int getId() {
        return id;
    }
    public String getName() {
        return name;
    }
}

public class FinalEmployee {
    public static void main(String[] args) {
        Employee emp = new Employee(117, "Aditi");
        System.out.println("ID: " + emp.getId());
        System.out.println("Name: " + emp.getName());
    }
}

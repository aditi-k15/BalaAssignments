package As4;

class DatabaseConnection {
    private static DatabaseConnection instance;
    private DatabaseConnection() {
        System.out.println("Database connected");
    }
    public static synchronized DatabaseConnection getInstance() {
        if (instance == null) {
            instance = new DatabaseConnection();
        }
        return instance;
    }
    public void execute(String query) {
        System.out.println("Executing: " + query);
    }
}
public class DatabaseFinal {
    public static void main(String[] args) {
        DatabaseConnection conn1 = DatabaseConnection.getInstance();
        DatabaseConnection conn2 = DatabaseConnection.getInstance();
        System.out.println("Same instance: " + (conn1 == conn2));
        conn1.execute("SELECT * FROM users");
    }
}


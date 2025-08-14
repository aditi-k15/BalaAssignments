import java.util.LinkedList;
import java.util.Queue;
public class CustomerService {
    static Queue<String> requests = new LinkedList<>();
    public static void main(String[] args) {
        System.out.println("Creation-O(1)");
        addRequest("Reset password");
        addRequest("Update address");
        serveNext();
        displayRequests();
    }
    static void addRequest(String request) {
        requests.add(request);
        System.out.println("Insertion-O(1)"+request);
    }
    static void serveNext() {
        String served = requests.poll(); // O(1)
        System.out.println("Deletion: O(1)" + served);
    }
    static void displayRequests() {
        System.out.println("Display:O(n)");
        for (String r : requests) {
            System.out.println(r);
        }
    }
}


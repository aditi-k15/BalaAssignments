package As5;

class NumberProcessor {
    public void processNumber(String input) {
        try {
            int num = Integer.parseInt(input);
            int result = num / 2;
            System.out.println("Result: " + result);
        } catch (NumberFormatException | ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

public class NumberAditi {
    public static void main(String[] args) {
        NumberProcessor np = new NumberProcessor();
        np.processNumber("10");
        np.processNumber("aditi");
        np.processNumber("0");
    }
}


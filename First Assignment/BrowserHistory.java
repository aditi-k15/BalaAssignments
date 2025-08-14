import java.util.Stack;
public class BrowserHistory {
    static Stack<String> stack1 = new Stack<>();
    static Stack<String> stack2 = new Stack<>();
    public static void main(String[] args) {
        System.out.println("Creation O(1) ");
        visitPage("google.com");
        visitPage("youtube.com");
        goBack();
        goFront();
    }
    static void visitPage(String url) {
        stack1.push(url);
        stack2.clear();
        System.out.println("Insertion: O(1)" + url);
    }

    static void goBack() {
        if (!stack1.isEmpty()) {
            stack2.push(stack1.pop());
        }
    }

    static void goFront() {
        if (!stack2.isEmpty()) {
            stack1.push(stack2.pop());
        }
    }
}



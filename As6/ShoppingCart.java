package As6;

import java.util.ArrayList;

class ShoppingCart {
    private ArrayList<String> items = new ArrayList<>();
    public void addItem(String item) {
        items.add(item);
        System.out.println("Added: " + item);
    }
    public void removeItem(int index) {
        if (index >= 0 && index < items.size()) {
            System.out.println("Removed: " + items.remove(index));
        } else {
            System.out.println("Invalid index!");
        }
    }
    public String getItem(int index) {
        if (index >= 0 && index < items.size()) {
            return items.get(index);
        } else {
            return "Invalid index!";
        }
    }
    public static void main(String[] args) {
        ShoppingCart cart = new ShoppingCart();
        cart.addItem("Laptop");
        cart.addItem("Mouse");
        cart.addItem("Keyboard");
        cart.addItem("Monitor");
        cart.addItem("Earphones");
        cart.addItem("Headphones");
        System.out.println("Item at index 2: " + cart.getItem(2));
        cart.removeItem(3);
        System.out.println("Item at index 3 after removal: " + cart.getItem(3));
    }
}


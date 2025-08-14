
import java.util.ArrayList;
public class PenBox {
    private ArrayList<Pen> pens = new ArrayList<>();
    public void addPen(Pen p) {
        pens.add(p);
    }
    public void removePen(int index) {
        if (index >= 0 && index < pens.size()) pens.remove(index);
    }
    public void listPens() {
        if (pens.isEmpty()) {
            System.out.println("No pens in box.");
            return;
        }
        for (Pen p : pens) {
            System.out.println(p.getDetails());
        }
    }
    public void findPenByColor(String color) {
        boolean found = false;
        for (Pen p : pens) {
            if (p.getColor().equalsIgnoreCase(color)) {
                System.out.println(p.getDetails());
                found = true;
            }
        }
        if (!found) {
            System.out.println("No pen found with color: " + color);
        }
    }
}

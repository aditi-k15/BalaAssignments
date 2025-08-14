public class Main {
    public static void main(String[] args) {
        Pen p1 = new Pen(50, "Blue", "Ballpoint");
        Pen p2 = new Pen(80, "Black", "Gel");
        Pen p3 = new Pen(60, "Blue", "Fountain");
        p1.refillInk(20);
        PenBox box = new PenBox();
        box.addPen(p1);
        box.addPen(p2);
        box.addPen(p3);
        System.out.println("\nAll Pens:");
        box.listPens();
        System.out.println("\nSearching for Blue Pens:");
        box.findPenByColor("Blue");
        System.out.println("\nSearching for Red Pens:");
        box.findPenByColor("Red");
    }
}

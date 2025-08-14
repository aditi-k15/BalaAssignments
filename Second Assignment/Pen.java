public class Pen {
    private int inkLevel;
    private String color;
    private String tipType;
    private final int penID;
    private static int count = 0;
    public Pen(int inkLevel, String color, String tipType) {
        this.inkLevel = inkLevel;
        this.color = color;
        this.tipType = tipType;
        this.penID = ++count;
    }

    public void refillInk(int amount) {
        inkLevel += amount;
        if (inkLevel > 100) inkLevel = 100;
        System.out.println("Pen " + penID + " refilled. Ink: " + inkLevel + "%");
    }

    public String getColor() {
        return color;
    }

    public String getDetails() {
        return "Pen " + penID + " , Color: " + color + " , Tip: " + tipType + " , Ink: " + inkLevel + "%";
    }
}

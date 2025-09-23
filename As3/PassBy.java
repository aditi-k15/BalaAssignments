class Pen {
    int inkLevel;
    String color;
    String type;

    public Pen(int inkLevel, String color, String type) {
        this.inkLevel = inkLevel;
        this.color = color;
        this.type = type;
    }
    public void setInkLevel(int inkLevel) {
        this.inkLevel = inkLevel;
    }
    public void setColor(String color) {
        this.color = color;
    }
    public void setType(String type) {
        this.type = type;
    }
    public String toString() {
        return "Pen{inkLevel=" + inkLevel + ", color=" + color + ", type=" + type + "}";
    }
}

public class PassBy {
    public static void changeInt(int num) {
        num = num + 10;
        System.out.println("Inside method (int): " + num);
    }
    public static void toggleBoolean(boolean flag) {
        flag = !flag;
        System.out.println("Inside method (boolean): " + flag);
    }
    public static void modifyPen(Pen p) {
        p.setInkLevel(50);
        p.setColor("Blue");
    }
    public static void modifyPenArray(Pen[] pens) {
        pens[0].setColor("Red");
        pens[0] = new Pen(100, "Green", "Gel");
    }
    public static void main(String[] args) {
        int x = 5;
        boolean flag = true;
        changeInt(x);
        toggleBoolean(flag);
        System.out.println("Outside method (int): " + x);
        System.out.println("Outside method (boolean): " + flag);
        Pen pen1 = new Pen(80, "Black", "Ball");
        System.out.println("Before: " + pen1);
        modifyPen(pen1);
        System.out.println("After: " + pen1);
        Pen[] pens = { new Pen(60, "Pink", "Ink"), new Pen(90, "Blue", "Gel") };
        System.out.println("Before Array: " + pens[0]);
        modifyPenArray(pens);
        System.out.println("After Array: " + pens[0]);
    }
}

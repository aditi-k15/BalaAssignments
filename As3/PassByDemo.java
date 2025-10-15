
class Pencil {
    int inkLevel;
    String color;
    String type;
    public Pencil(int inkLevel, String color, String type) {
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
        return "Pencil{inkLevel=" + inkLevel + ", color=" + color + ", type=" + type + "}";
    }
}
public class PassByDemo {
    public static void changeInt(int num) {
        num = num + 10;
        System.out.println("Inside method (int): " + num);
    }
    public static void toggleBoolean(boolean flag) {
        flag = !flag;
        System.out.println("Inside method (boolean): " + flag);
    }
    public static void modifyPencil(Pencil p) {
        p.setInkLevel(50);
        p.setColor("Blue");
    }
    public static void modifyPencilArray(Pencil[] pencils) {
        pencils[0].setColor("Red"); // modify existing object
        pencils[0] = new Pencil(100, "Green", "HB"); // replace with new object
    }
    public static void main(String[] args) {
        int x = 5;
        boolean flag = true;
        changeInt(x);
        toggleBoolean(flag);
        System.out.println("Outside method (int): " + x);
        System.out.println("Outside method (boolean): " + flag);
        Pencil pencil1 = new Pencil(80, "Black", "2B");
        System.out.println("\nBefore modify: " + pencil1);
        modifyPencil(pencil1);
        System.out.println("After modify: " + pencil1);
        Pencil[] pencils = {
                new Pencil(60, "Pink", "HB"),
                new Pencil(90, "Blue", "2B")
        };
        System.out.println("\nBefore Array[0]: " + pencils[0]);
        modifyPencilArray(pencils);
        System.out.println("After Array[0]: " + pencils[0]);
    }
}


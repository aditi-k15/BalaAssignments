public class String1 {
    public static void main(String[] args) {
        String str1 = "Hello";
        String str2 = str1;
        str1 = str1 + "Aditi";
        System.out.println("str1 = " + str1);
        System.out.println("str2 = " + str2);
        String a = "Java";
        String b = "Java";
        String c = new String("Java");
        String d = new String("Java");
        System.out.println("a == b: " + (a == b));
        System.out.println("c == d: " + (c == d));
        System.out.println("a.equals(c): " + a.equals(c));
        long start1 = System.currentTimeMillis();
        String s = "";
        for (int i = 0; i < 1000; i++) {
            s = s + "a";
        }
        long end1 = System.currentTimeMillis();
        System.out.println("Time with String: " + (end1 - start1) );
        long start2 = System.currentTimeMillis();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 1000; i++) {
            sb.append("a");
        }
        long end2 = System.currentTimeMillis();
        System.out.println("Time with StringBuilder: " + (end2 - start2));
    }
}


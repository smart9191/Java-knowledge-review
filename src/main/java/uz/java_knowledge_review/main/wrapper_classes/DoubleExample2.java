package uz.java_knowledge_review.main.wrapper_classes;

public class DoubleExample2 {
    public static void main(String[] args) {
        Double pi = Double.valueOf(3.14159);
        double val = pi.doubleValue();

        System.out.println("Double qiymat: " + pi);
        System.out.println("Primitive qiymat: " + val);

        // Foydali metodlar
        String strPi = Double.toString(pi);
        double parsed = Double.parseDouble("2.718");

        System.out.println("Double ni Stringga: " + strPi);
        System.out.println("String '2.718' ni double ga parse qilish: " + parsed);
    }
}

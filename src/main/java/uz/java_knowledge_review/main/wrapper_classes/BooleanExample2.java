package uz.java_knowledge_review.main.wrapper_classes;

public class BooleanExample2 {
    public static void main(String[] args) {
        Boolean bool = Boolean.valueOf(true);
        boolean b = bool.booleanValue();

        System.out.println("Boolean qiymat: " + bool);
        System.out.println("Primitive qiymat: " + b);

        // Foydali metodlar
        boolean parsed = Boolean.parseBoolean("TrUe");
        System.out.println("String 'TrUe' ni boolean ga parse qilish: " + parsed);
    }
}


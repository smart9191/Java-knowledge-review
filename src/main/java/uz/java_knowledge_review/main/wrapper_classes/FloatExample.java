package uz.java_knowledge_review.main.wrapper_classes;

public class FloatExample {
    public static void main(String[] args) {
        Float f = Float.valueOf(1.23f);
        float num = f.floatValue();

        System.out.println("Float qiymat: " + f);
        System.out.println("Primitive qiymat: " + num);

        // Foydali metodlar
        String str = Float.toString(5.5f);
        float parsed = Float.parseFloat("7.77");

        System.out.println("Float ni Stringga: " + str);
        System.out.println("String '7.77' ni float ga parse qilish: " + parsed);
    }
}


package uz.java_knowledge_review.main.wrapper_classes;

public class LongExample2 {
    public static void main(String[] args) {
        Long l = Long.valueOf(123456789L);
        long val = l.longValue();

        System.out.println("Long qiymat: " + l);
        System.out.println("Primitive qiymat: " + val);

        // Foydali metodlar
        String hex = Long.toHexString(255);
        long parsed = Long.parseLong("1000");

        System.out.println("255 ning 16 likda: " + hex);
        System.out.println("String '1000' ni long ga parse qilish: " + parsed);
    }
}


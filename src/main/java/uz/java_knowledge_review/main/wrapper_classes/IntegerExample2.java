package uz.java_knowledge_review.main.wrapper_classes;

public class IntegerExample2 {
    public static void main(String[] args) {
        Integer num = Integer.valueOf(100);       // primitive -> wrapper
        int x = num.intValue();                   // wrapper -> primitive

        System.out.println("Integer qiymat: " + num);
        System.out.println("Primitive qiymat: " + x);

        // Foydali metodlar
        String bin = Integer.toBinaryString(10);
        int parsed = Integer.parseInt("42");

        System.out.println("10 ning 2 likda: " + bin);
        System.out.println("String '42' ni int ga parse qilish: " + parsed);
    }
}

/**
  == obyektlarni solishtiradi.

 equals() qiymatni solishtiradi.

 128 va undan katta sonlar uchun Integer caching ishlamaydi, shuning uchun == false chiqadi.

 */
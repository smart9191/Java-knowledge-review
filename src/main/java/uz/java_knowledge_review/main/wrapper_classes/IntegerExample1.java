package uz.java_knowledge_review.main.wrapper_classes;

public class IntegerExample1 {
    public static void main(String[] args) {
        Integer num1 = 100;
        Integer num2 = Integer.valueOf("200"); // String -> Integer
        Integer num3 = null;

        // int qiymatga unboxing
        int sum = num1 + num2; // Unboxing

        System.out.println("Yig'indi: " + sum);

        // Ehtiyot bo‘lish: num3 null bo‘lsa Unboxing xato beradi!
        if (num3 != null) {
            int val = num3; // Bu NullPointerException bo‘lishi mumkin
        }

        // equals() - qiymat solishtirish
        Integer a = 128;
        Integer b = 128;

        System.out.println("a.equals(b): " + a.equals(b)); // true
        System.out.println("a == b: " + (a == b));         // false (obyektlar boshqa!)
    }
}

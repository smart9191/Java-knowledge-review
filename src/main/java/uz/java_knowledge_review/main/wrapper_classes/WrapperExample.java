package uz.java_knowledge_review.main.wrapper_classes;

import java.util.ArrayList;

public class WrapperExample {
    public static void main(String[] args) {
        // int (primitive) -> Integer (wrapper)
        int a = 5;

        // Autoboxing: int to Integer (automatik o‘rash)
        Integer aObj = a;

        // Unboxing: Integer to int (ochish)
        int b = aObj;

        System.out.println("Primitive a: " + a);
        System.out.println("Wrapper aObj: " + aObj);
        System.out.println("Unboxed b: " + b);

        // ArrayList faqat obyektlarni saqlaydi
        ArrayList<Integer> list = new ArrayList<>();
        list.add(10);       // Autoboxing int -> Integer
        list.add(20);
        list.add(30);

        int sum = 0;
        for (Integer num : list) {
            sum += num;     // Unboxing: Integer -> int
        }

        System.out.println("Listdagi sonlar yig'indisi: " + sum);
    }
}

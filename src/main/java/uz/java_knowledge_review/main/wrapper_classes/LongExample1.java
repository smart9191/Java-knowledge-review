package uz.java_knowledge_review.main.wrapper_classes;

public class LongExample1 {
    public static void main(String[] args) {
        Long l1 = 1000L;
        Long l2 = Long.valueOf("2000");

        long result = l1 + l2;
        System.out.println("Yig'indi: " + result);

        // compareTo()
        System.out.println("compareTo: " + l1.compareTo(l2));
    }
}

//Integer x = null;
//int y = x; // ⚠️ NullPointerException


/**✨ Qisqacha eslatma
Autoboxing: primitive -> Wrapper (int -> Integer)
Unboxing: Wrapper -> primitive (Integer -> int)
        == obyekt manzillarini taqqoslaydi
equals() qiymatlarni taqqoslaydi
compareTo() o‘lchov beradi (<0, 0, >0) */

/**
 *
 * 🟢 Muhim metodlar barchasi uchun o‘xshash:
 * parseXxx(String s) → Stringni primitivega aylantiradi.
 *
 * toString() → primitive/wrapperni Stringga aylantiradi.
 *
 * compareTo() → wrapper qiymatlarni solishtiradi.
 *
 * equals() → obyektlarni tengligini tekshiradi.
  */
package uz.java_knowledge_review.main.wrapper_classes;

public class CharacterExample2 {
    public static void main(String[] args) {
        Character ch = Character.valueOf('A');
        char c = ch.charValue();

        System.out.println("Character qiymat: " + ch);
        System.out.println("Primitive char: " + c);

        // Foydali metodlar
        System.out.println("A harfi raqammi? " + Character.isDigit('A'));
        System.out.println("7 belgisi raqammi? " + Character.isDigit('7'));
        System.out.println("a harfi katta harfmi? " + Character.isUpperCase('a'));
    }
}


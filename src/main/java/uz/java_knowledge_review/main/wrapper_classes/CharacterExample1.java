package uz.java_knowledge_review.main.wrapper_classes;

public class CharacterExample1 {
    public static void main(String[] args) {
        Character ch = 'A';
        char lower = Character.toLowerCase(ch);

        System.out.println("Kichik harf: " + lower);

        // isDigit(), isLetter()
        System.out.println("Is 'A' harfmi? " + Character.isLetter(ch));
        System.out.println("Is 'A' raqammi? " + Character.isDigit(ch));
    }
}


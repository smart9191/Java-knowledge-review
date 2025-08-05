package uz.java_knowledge_review.main.mutable_immutable;

public class StringExample {
    public static void main(String[] args) {
        String s1 = "Hello";

        String s2 = s1.concat(" World");

        System.out.println("s1: " + s1);  // "Hello"
        System.out.println("s2: " + s2);  // "Hello World"
    }
}


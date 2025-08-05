package uz.java_knowledge_review.main.mutable_immutable;

public final class Student {
    private final String name;
    private final int age;

    // Constructor
    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Faqat getterlar
    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }
}


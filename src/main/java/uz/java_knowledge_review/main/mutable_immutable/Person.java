package uz.java_knowledge_review.main.mutable_immutable;

/** Mutable sinflarga */

public class Person {
    private String name;
    private int age;

    // Constructor
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Getter va Setter metodlari
    public String getName() {
        return name;
    }

    public void setName(String name) { // O'ZGARTIRISH mumkin
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) { // O'ZGARTIRISH mumkin
        this.age = age;
    }
}

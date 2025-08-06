package uz.java_knowledge_review.main.stack_heap;

public class MemoryExample {

    public static void main(String[] args) {
        int a = 10; // Stack memory (primitive type)
        Person p1 = new Person("Ali"); // Heap memory (object)

        p1.sayHello();

        Person p2 = p1; // p2 ham xuddi o‘sha ob'ektni ko‘rsatadi (heapda bitta)
        p2.name = "Vali";

        p1.sayHello(); // Ali emas, Vali chiqadi - sababi heapda bitta object bor
    }
}

class Person {
    String name;

    Person(String name) {
        this.name = name;
    }

    void sayHello() {
        System.out.println("Salom, men " + name);
    }
}


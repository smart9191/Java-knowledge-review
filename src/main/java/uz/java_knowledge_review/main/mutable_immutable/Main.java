package uz.java_knowledge_review.main.mutable_immutable;

public class Main {
    public static void main(String[] args) {
        Person p = new Person("Ali", 25);
        System.out.println(p.getName()); // Ali

        // Qiymatni o‘zgartiramiz:
        p.setName("Vali");
        System.out.println(p.getName()); // Vali


        Student s = new Student("Zafar", 20);
        System.out.println(s.getName()); // Zafar
    }
}

/**
  1. Tushunchaning asl mohiyati:
 Mutable = o‘zgartirilishi mumkin bo‘lgan narsa (obyekt, struktur, qiymat)

 Immutable = yaratilgandan so‘ng o‘zgartirib bo‘lmaydigan narsa
  */
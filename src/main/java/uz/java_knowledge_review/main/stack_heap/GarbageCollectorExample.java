package uz.java_knowledge_review.main.stack_heap;

public class GarbageCollectorExample {

    public static void main(String[] args) {
        Person p1 = new Person("Ali");
        p1 = null; // Endi bu objectga reference yo'q — GC uni o'chirishi mumkin

        System.gc(); // Garbage Collectorni qo‘lbola chaqirish (lekin kafolat emas)
    }

    protected void finalize() {
        System.out.println("Object yo'q qilindi!");
    }
}


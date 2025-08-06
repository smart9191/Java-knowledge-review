package uz.java_knowledge_review.main.stack_heap;

import java.lang.ref.Cleaner;

public class SafeCleanupExample {

    private static final Cleaner cleaner = Cleaner.create();

    static class Resource implements Runnable {
        private final Cleaner.Cleanable cleanable;

        Resource() {
            this.cleanable = cleaner.register(this, this);
        }

        @Override
        public void run() {
            System.out.println("Resurs tozalanmoqda...");
        }
    }

    public static void main(String[] args) {
        Resource r = new Resource();
        r = null;
        System.gc(); // Bu ham kafolatli emas, lekin test uchun
    }
}


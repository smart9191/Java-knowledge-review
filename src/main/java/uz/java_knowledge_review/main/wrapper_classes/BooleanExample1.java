package uz.java_knowledge_review.main.wrapper_classes;

public class BooleanExample1 {
    public static void main(String[] args) {
        Boolean b1 = Boolean.TRUE;
        Boolean b2 = Boolean.parseBoolean("false");

        if (b1) {
            System.out.println("b1 TRUE ga teng");
        }
        System.out.println("b2 qiymati: " + b2);
    }
}


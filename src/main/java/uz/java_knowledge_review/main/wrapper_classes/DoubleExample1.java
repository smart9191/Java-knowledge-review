package uz.java_knowledge_review.main.wrapper_classes;

public class DoubleExample1 {
    public static void main(String[] args) {
        Double d1 = 10.5;
        Double d2 = Double.parseDouble("20.3");

        double sum = d1 + d2; // Unboxing
        System.out.println("Yig'indi: " + sum);

        // compareTo()
        int cmp = d1.compareTo(d2);
        if (cmp < 0) {
            System.out.println(d1 + " kichik " + d2 + " dan");
        }
    }
}


package uz.java_knowledge_review.main.mutable_immutable;

import java.util.ArrayList;
import java.util.List;

public class Collections {

    List<String> list = List.of("A", "B", "C");

    List<String> list2 = new ArrayList<>();

    public static void main(String[] args) {
        Collections c = new Collections();
        //c.list.add("D");
        c.list2.add("D");
        System.out.println(c.list2);
    }
}

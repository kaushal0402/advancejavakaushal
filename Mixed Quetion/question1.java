import java.util.*;

public class question1 {
    public static void main(String[] args) {

        List<Integer> l = List.of(60, 30, 50, 70, 50, 80, 67, 40, 80, 90);

        l.stream()
         .map(s -> (s >= 60) ? "Pass" : "Fail")   // ternary operator
         .forEach(System.out::println);
    }
}
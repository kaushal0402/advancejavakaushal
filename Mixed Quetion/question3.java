import java.util.*;

public class question3 {
    public static void main(String[] args) {

        List<Integer> l = List.of(45, 31, 50, 73, 50, 81, 67, 40, 80, 97);

        l.stream()
         .filter(s -> s%2==0).map(s->s*s)  
         .forEach(System.out::println);
    }
} 
  


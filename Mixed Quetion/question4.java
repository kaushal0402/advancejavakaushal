import java.util.*;

public class question4 {
    public static void main(String[] args) {

        List<Integer> l = List.of(45, 31, 50, 73, 50, 81, 67, 40, 80, 97);

        int result=l.stream()
         .filter(s -> s%2!=0).map(s->s*2).reduce(0, (a, b) -> a + b);
         System.out.println(result);
    }
} 
  

 
  


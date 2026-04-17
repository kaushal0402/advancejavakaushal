import java.util.*;

public class question10 {
    public static void main(String[] args) {

        List<Integer> l = List.of(1,1,2,3,3,4,2,3,4,5,6,7,8,6,6,8);

        int result=l.stream().distinct()
         .filter(s -> s%2==0).map(s->s*s).reduce(0, (a, b) -> a + b);
         System.out.println(result);
    }
} 
import java.util.*;
public class quetion2 {
  public static void main(String[] args) {
    List<Integer> l=List.of(12,34,655,123,334,23,54,231,34,89);
   long count= l.stream().filter(s->s>50).count();
   System.out.println("Count of numbers greater than 50: "+count);
  }
  
}
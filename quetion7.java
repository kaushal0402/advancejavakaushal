import java.util.*;
public class quetion7 {
  public static void main(String[] args) {
    List<Integer> p=List.of(12,9,45,5,22,30,12,41,33,50,11);
    p.stream().filter(k->k%2!=0).forEach(System.out::println);
  }  
}

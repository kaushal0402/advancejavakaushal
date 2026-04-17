import java.util.*;
public class quetion12 {
  public static void main(String[] args) {
    List<Integer> l=List.of(1,21,13,24,15,32,23);
    l.stream().map(k->k+10).forEach(System.out::println);
  }  
}

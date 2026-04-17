import java.util.*;
public class quetion17 {
  public static void main(String[] args) {
    List<Integer> l=List.of(1,21,13,24,15,32,23);
    l.stream().map(k->k*2).forEach(System.out::println);
    // List<Integer> doubled = l.stream().map(e -> e * 2).toList();

    // System.out.println(doubled);
  }  
}

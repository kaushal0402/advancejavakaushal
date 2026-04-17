import java.util.*;
public class quetion16 {
  public static void main(String[] args) {
    List<Integer> l=List.of(12,34,655,123,334,23,54,231,34,89);
    l.stream().map(e->e*e).forEach(System.out::println);
  }
}

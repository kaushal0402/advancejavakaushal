import java.util.*;
public class Q1 {
  public static void main(String[] args) {
    List<String> list=List.of("Java","Python","C++","JavaScript");
    list.stream().map(a->a).forEach(System.out::println);
    
  }
}
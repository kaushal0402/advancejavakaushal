import java.util.*;
public class quetion8 {
  public static void main(String[] args) {
     List<String> s=List.of("ayush","bhanu","shyam","jitendra","kaushal","eshu");
    s.stream().filter(a->a.contains("a")).forEach(System.out::println);
  }
}
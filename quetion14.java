import java.util.*;
public class quetion14 {
  public static void main(String[] args) {
    List<String> s=List.of("ayush","bhanu","shyam","jitendra","kaushal","eshu");
    s.stream().map(a->a.charAt(0)).forEach(System.out::println);
    
  }
}


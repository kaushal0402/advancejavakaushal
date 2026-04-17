import java.util.*;
public class quetion5 {
  public static void main(String[] args) {
    List<String> s=List.of("ayush","bhanu","shyam","ankit","jitendra","kaushal","eshu","ajay","bhavishya");
  s.stream().filter(k->k.endsWith("a")).forEach(System.out::println);
  }  
}

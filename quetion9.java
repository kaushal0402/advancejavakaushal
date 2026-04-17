import java.util.*;
public class quetion9 {
  public static void main(String[] args) {
     List<String> s=List.of("ayush","bhanu","shyam","jitendra","kaushal","eshu");
    s.stream().filter(a->a.length()>5).forEach(System.out::println);
  }  
}

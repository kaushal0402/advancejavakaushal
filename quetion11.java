import java.util.*;
public class quetion11 {
  public static void main(String[] args) {
    List<String> s=List.of("ayush","bhanu","shyam","jitendra","kaushal","eshu");
    s.stream().map(a->a.toUpperCase()).forEach(System.out::println);
}  
}

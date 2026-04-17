import java.util.*;
public class quetion4 {
public static void main(String[] args) {
  List<String> s=List.of("ayush","bhanu","shyam","ankit","jitendra","kaushal","eshu","ajay");
  s.stream().filter(k->k.startsWith("a")).forEach(System.out::println);
    
}  
}

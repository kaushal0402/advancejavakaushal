import java.util.*;
public class quetion3 {
  public static void main(String[] args) {
    List<Integer> p=List.of(-12,-34,45,-75,22,30,12,41,33,50,11);
    p.stream().filter(k->k>20).forEach(System.out::println);
  }  
}

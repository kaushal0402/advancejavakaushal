import java.util.*;
public class quetion15 {
  public static void main(String[] args) {
    
    List<Integer> p=List.of(-12,34,45,-75,22,-30,12,41,-33,50,11);
    p.stream().map(k->k<0?0:k).forEach(System.out::println);
  }
}

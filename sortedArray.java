import java.util.*;
public class sortedArray {
  public static void main(String[] args) {
    List<Integer> l=List.of(12,34,123,43,145,5,54);
    // method 1
    List<Integer> l1=l.stream().sorted(Comparator.reverseOrder()).toList();
    System.out.println(l1);
    // method 2
    // List<Integer> l2=l.stream().sorted((x,y)->x.compareTo(y)).toList();
    // System.out.println(l2);

    int minimum=l.stream().min((x,y)->x.compareTo(y)).get();
    
    System.out.println(minimum);

    int maximum=l.stream().max((x,y)->x.compareTo(y)).get();
    System.out.println(maximum);
    
  }
}
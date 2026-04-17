import java.util.*;
public class Q7 {
  public static void main(String[] args) {
    List<Integer> list=List.of(12,34,45,23,45,565,76,41,67,89,78,76,97);
    List<Integer> ans=list.stream().filter(a->a%2!=0).toList();
    System.out.println(ans);
  }
}

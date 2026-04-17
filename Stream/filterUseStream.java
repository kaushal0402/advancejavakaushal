import java.util.*;
public class filterUseStream {
  public static void main(String[] args) {
    List<Integer> l=List.of(1,23,43,12,34,4,34,343,56,67,89);
    List<Integer> ans=l.stream().filter(s->s%2==0).sorted().toList();

    System.out.println(ans);
    // List<Integer> ans1=l.stream().sorted().map(s->s/2).distinct().toList();
    // System.out.println(ans1);
  }
}

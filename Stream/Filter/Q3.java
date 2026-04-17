import java.util.*;
public class Q3 {
  public static void main(String[] args) {
    List<Integer> list=List.of(10,-24,31,44,-55,66,-74,38,59);
    List<Integer> ans=list.stream().filter(a->a>=20).toList();
    System.out.println(ans);
    
  }
}

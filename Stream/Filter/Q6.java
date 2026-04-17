import java.util.List;
public class Q6 {
  public static void main(String[] args) {
    List<Integer> list=List.of(12,34,12,-12,34-34,0,-1,-233,123,43,-344);
    List<Integer> ans=list.stream().filter(a->a>0).toList();
    System.out.println(ans);
  }
}

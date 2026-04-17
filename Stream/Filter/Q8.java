import java.util.List;

public class Q8 {
  public static void main(String[] args) {
    List<String> list=List.of("arunita","aman","satyartha","anshul","alok","sushant","java","lokesh");
    List<String> ans=list.stream().filter(a->a.contains("a")).toList();
    System.out.println(ans);
  }
}

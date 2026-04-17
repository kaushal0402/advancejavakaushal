import java.util.List;

public class Q5 {
  public static void main(String[] args) {
    List<String> list=List.of("arunita","aman","satyartha","anshul","alok","sushant","java");
    List<String> ans=list.stream().filter(a->a.endsWith("a")).toList();
    System.out.println(ans);
  }
}

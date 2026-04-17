import java.util.List;

public class Q9 {
  public static void main(String[] args) {
    List<String> list=List.of("arunita","aman","satyartha","anshul","alok","sushant","java");
    List<String> ans=list.stream().filter(a->a.length()>5).toList();
    System.out.println(ans);
  }
}

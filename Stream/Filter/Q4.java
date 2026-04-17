import java.util.*;
public class Q4 {
  public static void main(String[] args) {
    List<String> list=List.of("kaushal","aman","satyarth","anshul","alok","sushant");
    List<String> ans=list.stream().filter(a->a.startsWith("a")).toList();
    System.out.println(ans);

  }
}

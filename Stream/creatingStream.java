import java.util.*;
import java.util.stream.Stream;
public class creatingStream {
  public static void main(String[] args) {
    List<String> list=Arrays.asList("kaushal","apple","banana","cherry");
    Stream<String> myStream=list.stream();
   
    String[] array={"apple","banana","cherry"};
    Stream<String> stream1=Arrays.stream(array);

    Stream<Integer> intergerStream=Stream.of(12,23,34,232);

    Stream<Integer> limit=Stream.iterate(0,n->n+1 ).limit(100);

    Stream<Integer> limit1= Stream.generate(()->(int)Math.random()*100).limit(100);
  }
}
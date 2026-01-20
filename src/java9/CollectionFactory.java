package java9;

import java.io.Serializable;
import java.util.*;

public class CollectionFactory {
    public static void main(String[] args) {
        //its a unmodified collection
      //replaces this  Collections.unmodifiableCollection(Arrays.asList("new", "learning", "words"));
        List<String> strings = List.of("new", "learning", "words");

        //Similaryly set and map
       Set<String> set= Set.of("new", "learning", "words");
        Map<String, Integer> hello = Map.of("hello", 200, "new",300);

    }
}

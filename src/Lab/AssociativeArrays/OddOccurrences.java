package Lab.AssociativeArrays;

import java.util.*;
import java.util.stream.Collectors;

public class OddOccurrences {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);

        String[]words=scanner.nextLine().toLowerCase().split(" ");

        Map<String,Integer> elements=new LinkedHashMap<>();

        for (String word:words) {
            elements.putIfAbsent(word,0);
            elements.put(word,elements.get(word)+1);
        }
        List<String> keys=new ArrayList<>();
        for (Map.Entry<String,Integer>entry: elements.entrySet()) {
            if (entry.getValue()%2!=0){
                keys.add(entry.getKey());
            }
        }
        System.out.print(String.join(", ",keys));
        // може да се отпечата и по този начин->
        //elements.entrySet().stream().filter(entry->entry.getValue()%2!=0).forEach(->System.out.println());
    }
}

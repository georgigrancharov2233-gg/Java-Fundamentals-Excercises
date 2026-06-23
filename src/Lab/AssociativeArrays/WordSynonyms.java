package Lab.AssociativeArrays;

import java.util.*;

public class WordSynonyms {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);

        int count=Integer.parseInt(scanner.nextLine());

        Map<String, List<String>> synonymsDictionary=new LinkedHashMap<>();

        for (int i = 0; i <count ; i++) {
            String word= scanner.nextLine();
            String synonym= scanner.nextLine();
            //записваме думата и нейния синоним
            synonymsDictionary.putIfAbsent(word,new ArrayList<>());
            synonymsDictionary.get(word).add(synonym);

        }
        for (Map.Entry<String,List<String>> word:synonymsDictionary.entrySet()) {
            //entry
            //entry.getKey=дума
            //entry.getValue= списък със синоними
            List<String>synonymsList=word.getValue();
            System.out.printf("%s - %s%n",word.getKey(),String.join(", ",synonymsList));
        }

    }
}

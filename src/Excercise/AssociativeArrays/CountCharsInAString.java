package Excercise.AssociativeArrays;

import java.util.*;

public class CountCharsInAString {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);

        String[] text= scanner.nextLine().split(" ");

        Map<Character,Integer> charCounter=new LinkedHashMap<>();

        for (String word:text) {
            for (int i = 0; i <word.length() ; i++) {
              char letter=word.charAt(i);
              charCounter.putIfAbsent(letter,0);
              charCounter.put(letter,charCounter.get(letter)+1);
            }
        }
        for (Map.Entry<Character,Integer>entry:charCounter.entrySet()) {
            System.out.printf("%c -> %d%n",entry.getKey(),entry.getValue());
        }


    }
}

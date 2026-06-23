package Lab.TextProcessing;

import java.util.Scanner;

public class RepeatStrings {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);

        String[] arrayStrings=scanner.nextLine().split(" ");
        StringBuilder result=new StringBuilder();
        for (String word:arrayStrings) {
            int count=word.length();
            for (int i = 0; i <count ; i++) {
                result.append(word);
            }
        }
        System.out.println(result.toString());
    }
}

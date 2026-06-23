package Excercise.TextProcessing;

import java.util.Scanner;

public class ReplaceRepeatingChars {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);

        String text= scanner.nextLine();
        if (text.isEmpty()){
            return;
        }


       StringBuilder sb=new StringBuilder();

        char[]letters=text.toCharArray();
        sb.append(letters[0]);
        for (int i = 1; i <letters.length ; i++) {
            char currentSymbol=letters[i];
            char previousSymbol=letters[i-1];
            if (currentSymbol!=previousSymbol){
                sb.append(currentSymbol);
            }
        }
        System.out.println(sb.toString());

    }
}

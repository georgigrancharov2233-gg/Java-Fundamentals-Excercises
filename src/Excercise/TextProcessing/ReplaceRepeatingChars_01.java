package Excercise.TextProcessing;

import java.util.Scanner;

public class ReplaceRepeatingChars_01 {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);

        String text= scanner.nextLine();
        StringBuilder result=new StringBuilder(text);

            ////aaaaabbbbbcdddeeeedssaa
        for (int index = 0; index <result.length()-1 ; index++) {

            if (result.charAt(index)==result.charAt(index+1)){
                result.deleteCharAt(index+1);
                index--;
            }

        }
        System.out.println(result);
    }

}

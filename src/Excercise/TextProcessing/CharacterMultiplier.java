package Excercise.TextProcessing;

import java.util.Scanner;

public class CharacterMultiplier {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);

        String input= scanner.nextLine();

        String firstText= input.split(" ")[0];
        String secondText= input.split(" ")[1];


        printSumCharacters(firstText,secondText);
        }

    private static void printSumCharacters(String firstText, String secondText) {

        int minLength=Math.min(firstText.length(),secondText.length());
        int sum=0;

        for (int i = 0; i <minLength ; i++) {
            char letterFirstText=firstText.charAt(i);
            char letterSecondText=secondText.charAt(i);

            sum+=letterFirstText*letterSecondText;
        }
        if (firstText.length()==secondText.length()){
            System.out.println(sum);
        }else if (firstText.length()>secondText.length()){
            for (int i = minLength; i <firstText.length() ; i++) {
                char nextSymbol=firstText.charAt(i);
                sum+=nextSymbol;
            }
            System.out.println(sum);
        }else {
            for (int i = minLength; i <secondText.length() ; i++) {
                char nextSymbol=secondText.charAt(i);
                sum+=nextSymbol;
            }
            System.out.println(sum);
        }
    }
}







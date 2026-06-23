package Excercise.Methods;

import java.util.Locale;
import java.util.Scanner;

public class VowelsCount {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);

        String input= scanner.nextLine().toLowerCase();


        countsVowels(input);

        }


    private static void countsVowels(String input) {
        int vowelsCount=0;
        for (int i = 0; i <input.length() ; i++) {
            char symbol=input.charAt(i);
            if (symbol=='a'|| symbol=='e'|| symbol=='o'|| symbol=='u'|| symbol=='i'){
                vowelsCount++;
            }
        }
        System.out.print(vowelsCount);
        }
    }


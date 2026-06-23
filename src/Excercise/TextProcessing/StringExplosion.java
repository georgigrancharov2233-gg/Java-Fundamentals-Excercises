package Excercise.TextProcessing;

import java.util.Scanner;

public class StringExplosion {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);


        String line= scanner.nextLine();
        StringBuilder textBuilder=new StringBuilder(line);

        int totalStrength=0;

        for (int i = 0; i < textBuilder.length(); i++) {

            char currentSymbol=textBuilder.charAt(i);

            if (currentSymbol=='>'){
                int stringExplosion=Integer.parseInt(textBuilder.charAt(i+1)+"");
                totalStrength+=stringExplosion;
            }else if (totalStrength>0){
                textBuilder.deleteCharAt(i);
                totalStrength--;
                i--;
            }
        }
        System.out.println(textBuilder);
    }
}



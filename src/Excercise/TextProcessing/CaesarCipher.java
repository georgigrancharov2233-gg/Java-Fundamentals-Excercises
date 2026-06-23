package Excercise.TextProcessing;

import java.util.Scanner;

public class CaesarCipher {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);

        String text= scanner.nextLine();
        String newText="";

        for (char letter:text.toCharArray()) {
            newText+=(char)(letter+3);
        }
        System.out.println(newText);
    }
}

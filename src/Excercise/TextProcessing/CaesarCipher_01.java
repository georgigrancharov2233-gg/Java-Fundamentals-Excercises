package Excercise.TextProcessing;

import java.util.Scanner;

public class CaesarCipher_01 {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);

        String text= scanner.nextLine();
        StringBuilder sb=new StringBuilder();

        for (char letter:text.toCharArray()) {
            char encryptedChar=(char)(letter+3);
            sb.append(encryptedChar);
        }
        System.out.println(sb.toString());
    }
}

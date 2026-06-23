package MoreExcercise.DataTypesAndVariables;

import java.util.Scanner;

public class DecryptingMessage {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);

        int keyNumber=Integer.parseInt(scanner.nextLine());
        int n=Integer.parseInt(scanner.nextLine());

        for (int i = 1; i <=n ; i++) {
            char currentChar=scanner.nextLine().charAt(0);
            char decryptedChar=(char)(currentChar+keyNumber);
            System.out.print(decryptedChar);
        }
    }
}

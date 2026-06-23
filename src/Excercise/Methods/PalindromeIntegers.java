package Excercise.Methods;

import java.util.Scanner;

public class PalindromeIntegers {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);

        String originalNumber= scanner.nextLine();
        String reversedNumber= "";

        while (!originalNumber.equals("END")){
            for (int i = originalNumber.length()-1; i >=0 ; i--) {
                reversedNumber += originalNumber.charAt(i);
            }
            if (originalNumber.equals(reversedNumber)){
                System.out.println("true");
            }else {
                System.out.println("false");
            }

            originalNumber= scanner.nextLine();
            reversedNumber="";
        }

    }
}

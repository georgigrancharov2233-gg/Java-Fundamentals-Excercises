package Excercise.Methods;

import java.util.Scanner;

public class PasswordValidator {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);

        String password= scanner.nextLine();


        if (!isInclusive(password)){
            System.out.println("Password must be between 6 and 10 characters");
        }
        if (!isDigitsAndLetters(password)){
            System.out.println("Password must consist only of letters and digits");
        }
        if (!hasOnlyTwoDigits(password)){
            System.out.println("Password must have at least 2 digits");
        }
        if (isInclusive(password)&& isDigitsAndLetters(password)&& hasOnlyTwoDigits(password)){
            System.out.println("Password is valid");
        }
    }

    private static boolean hasOnlyTwoDigits(String password) {
        int digitsCount = 0;
        for (int i = 0; i < password.length(); i++) {
            char symbol = password.charAt(i);
            if (Character.isDigit(symbol)) {
                digitsCount++;
            }
            if (digitsCount >= 2) {
                return true;
            }
        }
        return false;
    }



    private static boolean isDigitsAndLetters(String password) {

        for (int i = 0; i <password.length() ; i++) {
            char symbol=password.charAt(i);
            if (!Character.isLetterOrDigit(symbol)){
                return false;
            }
        }
        return true;
    }

    private static boolean isInclusive(String password) {
        if (password.length()>=6 && password.length()<=10){
            return true;
        }
        return false;
    }
}

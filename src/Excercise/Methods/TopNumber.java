package Excercise.Methods;

import java.util.IllegalFormatCodePointException;
import java.util.Scanner;

public class TopNumber {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int number = Integer.parseInt(scanner.nextLine());

        for (int currentNumber = 1; currentNumber <= number; currentNumber++) {
            if (isTopInteger(currentNumber)){
                System.out.println(currentNumber);
            }
        }
    }
        private static boolean isTopInteger ( int number){
            int oddDigitCount = 0;
            int sumDigits = 0;
            while (number > 0) {
                int currentDigit = number % 10;
                sumDigits += currentDigit;
                if (currentDigit % 2 != 0) {
                    oddDigitCount++;
                }
                number = number / 10;
            }
            return sumDigits % 8 == 0 && oddDigitCount >= 1;
        }
    }

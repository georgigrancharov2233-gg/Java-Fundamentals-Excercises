package Excercise.Methods;

import java.util.Scanner;

public class SmallestOfThreeNumbers {
    public static void main(String[] args) {
        Scanner scanner =new Scanner(System.in);

        int firstNumber=Integer.parseInt(scanner.nextLine());
        int secondNumber=Integer.parseInt(scanner.nextLine());
        int thirdNumber=Integer.parseInt(scanner.nextLine());

        isTheSmallestNumber(firstNumber,secondNumber,thirdNumber);
    }

    private static void isTheSmallestNumber(int firstNumber, int secondNumber, int thirdNumber) {
        int smallNumber=Integer.min(firstNumber,secondNumber);
        int smallestNumber=Integer.min(smallNumber,thirdNumber);
        System.out.println(smallestNumber);

    }
}

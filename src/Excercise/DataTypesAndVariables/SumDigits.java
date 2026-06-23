package Excercise.DataTypesAndVariables;

import java.util.Scanner;

public class SumDigits {
    public static void main(String[] args) {
        Scanner scanner =new Scanner(System.in);

        int number=Integer.parseInt(scanner.nextLine());
        int sumDigits=0;

        while (number>0){
            int currentDigit=number%10;
            sumDigits+=currentDigit;
            number=number/10;
        }
        System.out.println(sumDigits);
    }
}

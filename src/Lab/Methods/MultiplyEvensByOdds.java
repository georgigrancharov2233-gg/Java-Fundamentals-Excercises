package Lab.Methods;

import java.util.Scanner;

public class MultiplyEvensByOdds {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int number = Integer.parseInt(scanner.nextLine());

        System.out.println(getMultipleOfEvensAndOdds(number));


    }

    public static int getMultipleOfEvensAndOdds(int n) {
        int sumOdd=0;
        int sumEven=0;
        while (Math.abs(n) > 0) {
            int currentDigit =Math.abs(n%10);
            n = n / 10;
            if (currentDigit%2==0){
                sumEven+=currentDigit;
            }else {
                sumOdd+=currentDigit;
            }
        }
           return sumEven*sumOdd;
    }
}


package Lab.DataTypesAndVariables;

import java.util.Scanner;

public class RefactorSpecialNumbers {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);

        int n = Integer.parseInt(scanner.nextLine());

        for (int number = 1; number <= n; number++) {
            int sumOfDigits=0;
            int currentNumber=number;
            while (currentNumber > 0) {
                sumOfDigits += currentNumber % 10;
                currentNumber = currentNumber/ 10;
            }
            boolean isSpecial = (sumOfDigits == 5) || (sumOfDigits == 7) || (sumOfDigits == 11);

            if (isSpecial){
                System.out.printf("%d -> True%n", number);
            }else {
                System.out.printf("%d -> False%n",number);
            }

        }
    }
}

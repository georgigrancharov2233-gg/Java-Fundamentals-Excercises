package MoreExcercise.DataTypesAndVariables;

import java.util.Arrays;
import java.util.Scanner;

public class FromLeftToRight {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = Integer.parseInt(scanner.nextLine());

        for (int i = 1; i <= n; i++) {
            long[] nextNumber = Arrays.stream(scanner.nextLine().split(" ")).mapToLong(Long::parseLong).toArray();
            long leftNumber =nextNumber[0];
            long rightNumber =nextNumber[1];
            int sumDigits = 0;
            long biggerNumber =0;
            if (leftNumber > rightNumber) {
                biggerNumber = leftNumber;
            } else {
                biggerNumber = rightNumber;
            }
            long tempNum=Math.abs(biggerNumber);
            while (tempNum>0){
                sumDigits+=tempNum%10;
                tempNum=tempNum/10;
            }
            System.out.println(sumDigits);
        }
    }
}



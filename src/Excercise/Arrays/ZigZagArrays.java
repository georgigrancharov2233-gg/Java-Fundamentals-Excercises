package Excercise.Arrays;

import java.util.Arrays;
import java.util.Scanner;

public class ZigZagArrays {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);

        int numberArrays=Integer.parseInt(scanner.nextLine());
        int[] firstArray=new int[numberArrays];
        int [] secondArray=new int[numberArrays];

        for (int row = 1; row <=numberArrays ; row++) {
            int[] nextArray = Arrays.stream(scanner.nextLine().split(" ")).mapToInt(Integer::parseInt).toArray();
            int firstNumber=nextArray[0];
            int secondNumber=nextArray[1];


           if (row %2 !=0){
               firstArray[row-1]=firstNumber;
               secondArray[row-1]=secondNumber;

           }else {
               secondArray[row-1]=firstNumber;
               firstArray[row-1]=secondNumber;
           }
        }
        for (int number:firstArray) {
            System.out.print(number+" ");
        }
        System.out.println();
        for (int number:secondArray) {
            System.out.print(number+" ");
        }
    }
}

package Excercise.Methods;

import java.util.Scanner;

public class AddAndSubtract {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);

        int firstInt=Integer.parseInt(scanner.nextLine());
        int secondInt=Integer.parseInt(scanner.nextLine());
        int thirdInt=Integer.parseInt(scanner.nextLine());

        int sumResult=sumIntegers(firstInt,secondInt);
        int finalResult=subtractsInt(sumResult,thirdInt);

        System.out.println(finalResult);







    }

    private static int subtractsInt(int sumResult, int thirdInt) {
        return sumResult-thirdInt;
    }

    private static int sumIntegers(int firstInt, int secondInt){
         return firstInt+secondInt;
    }
}

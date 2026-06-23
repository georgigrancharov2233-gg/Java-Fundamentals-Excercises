package Excercise.Methods;

import java.util.Scanner;

public class FactorialDivision {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);

        int firstNumber=Integer.parseInt(scanner.nextLine());
        int secondNumber=Integer.parseInt(scanner.nextLine());

        long factorialFirstNumber=calculatesFactorial(firstNumber);
        long factorialSecondNumber=calculatesFactorial(secondNumber);

        double result=factorialFirstNumber*1.0/factorialSecondNumber;
        System.out.printf("%.2f",result);
        
    }

    private static long calculatesFactorial(int number) {
            long factorial=1;
        for (int i = 1; i <=number ; i++) {
            factorial=factorial*i;
        }
        return factorial;
    }

}

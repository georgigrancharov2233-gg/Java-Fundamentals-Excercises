package Lab.Methods;

import java.util.Scanner;

public class SignOfIntegerNumbers {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);

        int integer=Integer.parseInt(scanner.nextLine());

        printsInteger(integer);
    }
    public static void printsInteger(int number){
        if (number>0){
            System.out.printf("The number %d is positive.",number);
        }else if (number<0){
            System.out.printf("The number %d is negative.",number);
        }else
        System.out.printf("The number %d is zero.",number);
    }
}

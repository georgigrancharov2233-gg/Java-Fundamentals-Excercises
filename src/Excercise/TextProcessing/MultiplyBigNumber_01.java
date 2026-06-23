package Excercise.TextProcessing;

import java.util.Scanner;

public class MultiplyBigNumber_01 {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);


        int bigNumber= Integer.parseInt(scanner.nextLine());
        int smallNumber=Integer.parseInt(scanner.nextLine());


        StringBuilder reversedNumber=new StringBuilder();

        int remainder=0;
        if (bigNumber==0){
            System.out.println(0);
            return;
        }
        while (bigNumber>0){

            int currentDigit=bigNumber%10;
            int resultDigit=currentDigit*smallNumber;
            int digitToAdd=resultDigit+remainder;
            if (digitToAdd>9){
                reversedNumber.append(digitToAdd%10);

            }else {
                reversedNumber.append(digitToAdd);
            }
            remainder=digitToAdd/10;




            bigNumber=bigNumber/10;
        }
        if (remainder<=0){
            reversedNumber.reverse();
            System.out.println(reversedNumber.toString());
        }else {
            reversedNumber.append(remainder);
            reversedNumber.reverse();
            System.out.println(reversedNumber);
        }


    }
}

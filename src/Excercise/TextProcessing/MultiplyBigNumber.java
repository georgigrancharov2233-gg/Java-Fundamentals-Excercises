package Excercise.TextProcessing;

import java.util.Scanner;

public class MultiplyBigNumber {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);

        String firstNumber= scanner.nextLine();
        while (firstNumber.length() > 1 && firstNumber.charAt(0) == '0') {
            firstNumber = firstNumber.substring(1);
        }

        int multiplier=Integer.parseInt(scanner.nextLine());

        if (multiplier==0){
            System.out.println(0);
            return;
        }

        StringBuilder result=new StringBuilder();
        int reminder=0;


        for (int i =firstNumber.length()-1; i >=0 ; i--) {
            int digit=firstNumber.charAt(i)-'0';
            int total=(digit*multiplier)+reminder;

            result.append(total%10);
            reminder=total/10;
        }
        if (reminder>0){
            result.append(reminder);
        }
        System.out.println(result.reverse().toString());



    }
}

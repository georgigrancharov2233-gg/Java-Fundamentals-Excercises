package Lab.DataTypesAndVariables;

import java.util.Scanner;

public class SpecialNumbers {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);

        int n=Integer.parseInt(scanner.nextLine());



        for (int i = 1; i <=n ; i++) {
            int sumDigits=0;
            int currentNumber=i;
            while (currentNumber>0){
                sumDigits+=currentNumber%10;
                currentNumber=currentNumber/10;
            }
            boolean isSpecial=((sumDigits==5) || (sumDigits==7) || (sumDigits==11));
            if (isSpecial){
                System.out.printf("%d -> True%n",i);
            }else {
                System.out.printf("%d -> False%n",i);
            }
        }
    }
}

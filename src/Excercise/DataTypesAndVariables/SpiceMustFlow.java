package Excercise.DataTypesAndVariables;

import java.util.Scanner;

public class SpiceMustFlow {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);

        int startingYield=Integer.parseInt(scanner.nextLine());
        int operatingDaysCount=0;
        int expectedYield=startingYield;
        int extractedSpice=0;
        int consumables=26;

        while (expectedYield>=100){
            operatingDaysCount++;
            extractedSpice+=expectedYield;
            extractedSpice-=26;
            expectedYield-=10;

            if (expectedYield<100){
                extractedSpice-=consumables;
            }
        }
        System.out.println(operatingDaysCount);
        System.out.println(extractedSpice);
    }
}

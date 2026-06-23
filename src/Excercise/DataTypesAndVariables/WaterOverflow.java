package Excercise.DataTypesAndVariables;

import java.util.Scanner;

public class WaterOverflow {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);

        int capacity=255;
        int n=Integer.parseInt(scanner.nextLine());
        int totalPouredWater=0;

        for (int i = 1; i <=n ; i++) {
            int currentWaterQuantity=Integer.parseInt(scanner.nextLine());
            totalPouredWater+=currentWaterQuantity;

            if (totalPouredWater>capacity){
                System.out.println("Insufficient capacity!");
                totalPouredWater-=currentWaterQuantity;
            }
        }
        System.out.println(totalPouredWater);
    }
}

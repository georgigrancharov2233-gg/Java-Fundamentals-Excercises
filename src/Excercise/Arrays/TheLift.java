package Excercise.Arrays;

import java.util.Arrays;
import java.util.Scanner;

public class TheLift {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int numberOfPeople = Integer.parseInt(scanner.nextLine());

        int[] liftWagons = Arrays.stream(scanner.nextLine().split(" ")).mapToInt(Integer::parseInt).toArray();

        for (int i = 0; i < liftWagons.length; i++) {
            int freeSeats = 4 - liftWagons[i];
            if (freeSeats > 0) {
                if (numberOfPeople >= freeSeats) {
                    liftWagons[i] += freeSeats;
                    numberOfPeople -= freeSeats;
                } else {
                    liftWagons[i] += numberOfPeople;
                    numberOfPeople=0;
                    System.out.println("");
                }
            }
            if (numberOfPeople==0){
                break;
            }
        }
        boolean hasEmptySpots=false;
        for (int wagon:liftWagons) {
            if (wagon<4){
                hasEmptySpots=true;
                break;
            }
        }
        if (numberOfPeople==0 && hasEmptySpots){
            System.out.println("The lift has empty spots!");
        }else if (numberOfPeople>0 && !hasEmptySpots){
            System.out.printf("There isn't enough space! %d people in a queue!%n",numberOfPeople);
        }
        for (int i = 0; i <liftWagons.length ; i++) {
            System.out.print(liftWagons[i]);
            if (i<liftWagons.length-1){
                System.out.print(" ");
            }
        }
    }
}

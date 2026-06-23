package Excercise.DataTypesAndVariables;

import java.util.Scanner;

public class SnowBalls {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int snowballsCount = Integer.parseInt(scanner.nextLine());

        long snowballBestValue = -1;
        int bestSnow=0;
        int bestTime=0;
        int bestQuality=0;


        for (int i = 1; i <= snowballsCount; i++) {
            int snowballSnow = Integer.parseInt(scanner.nextLine());
            int snowballTime = Integer.parseInt(scanner.nextLine());
            int snowballQuality = Integer.parseInt(scanner.nextLine());
            double currentSnowballValue = Math.pow((snowballSnow / (double) snowballTime), snowballQuality);
            if (currentSnowballValue > snowballBestValue) {
                snowballBestValue = (long) currentSnowballValue;
                    bestSnow = snowballSnow;
                    bestTime = snowballTime;
                    bestQuality = snowballQuality;
            }
        }
        System.out.printf("%d : %d = %d (%d)%n", bestSnow, bestTime, snowballBestValue,bestQuality);

    }
}


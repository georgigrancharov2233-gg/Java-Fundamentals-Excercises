package MoreExcercise.DrawingFigures;

import java.util.Scanner;

public class RhombusOfStars {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);

        int n=Integer.parseInt(scanner.nextLine());

        for (int row = 1; row <=n ; row++) {
            for (int space = 0; space <n-row ; space++) {
                System.out.print(" ");
            }
            System.out.println("*");
        }
    }
}

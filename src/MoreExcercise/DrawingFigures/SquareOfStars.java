package MoreExcercise.DrawingFigures;

import java.util.Scanner;

public class SquareOfStars {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);

        int n=Integer.parseInt(scanner.nextLine());

        for (int rows = 0; rows <n ; rows++) {
            for (int cols = 0; cols <n ; cols++) {
                System.out.print("*"+" ");
            }
            System.out.println();
        }
    }
}

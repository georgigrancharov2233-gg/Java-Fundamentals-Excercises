package Excercise.DataTypesAndVariables;

import java.util.Scanner;

public class SumOfChars {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);

        int numberOfLines=Integer.parseInt(scanner.nextLine());
        int asciiSum=0;

        for (int i = 1; i <=numberOfLines ; i++) {
            char nextLetter =scanner.nextLine().charAt(0);
            asciiSum+=nextLetter;
        }
        System.out.println("The sum equals: "+asciiSum);
    }
}

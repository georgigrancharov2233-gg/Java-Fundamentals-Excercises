package Lab.Arrays;

import java.util.Scanner;

public class ReverseAnArrayOfStrings {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);

        String [] letters =scanner.nextLine().split(" ");

        for (int position = letters.length-1; position >=0 ; position--) {
            System.out.print(letters[position]+" ");
        }
    }
}

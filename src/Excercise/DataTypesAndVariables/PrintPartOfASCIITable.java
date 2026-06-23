package Excercise.DataTypesAndVariables;

import java.util.Scanner;

public class PrintPartOfASCIITable {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);

        int firstLetter=Integer.parseInt(scanner.nextLine());
        int lastLetter=Integer.parseInt(scanner.nextLine());

        for (char symbol = (char) firstLetter; symbol <=(char) lastLetter; symbol++) {

            System.out.print(symbol+" ");
        }
    }
}

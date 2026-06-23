package MoreExcercise.Arrays;

import java.util.Scanner;

public class KaminoFactory {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);

        int sequenceLength=Integer.parseInt(scanner.nextLine());
        String input= scanner.nextLine();

        while (!input.equals("Clone them")){
            String[] currentSequence=input.split("!+");
            input= scanner.nextLine();
        }
    }
}

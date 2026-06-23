package MoreExcercise.Arrays;

import java.util.Arrays;
import java.util.Scanner;

public class EncryptSortAndPrintArray {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);

        int numberOfStrings=Integer.parseInt(scanner.nextLine());
        int[] sums=new int[numberOfStrings];

        for (int i = 0; i <numberOfStrings ; i++) {
            String currentName= scanner.nextLine();
            int currentSum=0;
            for (int j = 0; j <currentName.length() ; j++) {
                char currentLetter=currentName.charAt(j);
                char checkLetter=Character.toLowerCase(currentLetter);
                if (checkLetter=='a' || checkLetter=='o' || checkLetter=='e' || checkLetter=='i' || checkLetter=='u'){
                    currentSum+=currentLetter*currentName.length();
                }else {
                    currentSum+=currentLetter/currentName.length();
                }
            }
            sums[i]=currentSum;



            }
        Arrays.sort(sums);
        for (int sum:sums) {
            System.out.println(sum);
        }
    }
}

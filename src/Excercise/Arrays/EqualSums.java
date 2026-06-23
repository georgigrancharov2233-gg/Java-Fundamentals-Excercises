package Excercise.Arrays;

import java.util.Arrays;
import java.util.Scanner;

public class EqualSums {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);

        int[] numbers = Arrays.stream(scanner.nextLine().split(" ")).mapToInt(Integer::parseInt).toArray();
        boolean isFound=false;
        for (int index = 0; index <numbers.length ; index++) {
            int leftSum=0;
            int rightSum=0;
            for (int i =index-1; i >=0 ; i--) {
                leftSum+=numbers[i];
            }
            for (int k = index+1; k <numbers.length; k++) {
                rightSum+=numbers[k];
            }
            if (leftSum==rightSum){
                isFound=true;
                System.out.println(index+" ");
                break;
            }
            }
        if (!isFound){
            System.out.println("no");
        }
    }
}

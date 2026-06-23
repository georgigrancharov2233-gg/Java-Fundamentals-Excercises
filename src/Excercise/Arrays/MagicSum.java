package Excercise.Arrays;

import java.util.Arrays;
import java.util.Scanner;

public class MagicSum {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);

        int[] numbers = Arrays.stream(scanner.nextLine().split(" ")).mapToInt(Integer::parseInt).toArray();
        int n=Integer.parseInt(scanner.nextLine());


        for (int index = 0; index <numbers.length ; index++) {
            for (int i = index+1; i <numbers.length ; i++) {
                int magicSum=numbers[index]+numbers[i];
                if (magicSum==n){
                    System.out.println(numbers[index]+" "+numbers[i] );
                }

            }
        }
    }
}

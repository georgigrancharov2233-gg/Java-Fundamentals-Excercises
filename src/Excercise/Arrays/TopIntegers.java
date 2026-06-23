package Excercise.Arrays;

import java.util.Arrays;
import java.util.Scanner;

public class TopIntegers {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);

        int[] numbers = Arrays.stream(scanner.nextLine().split(" ")).mapToInt(Integer::parseInt).toArray();


        for (int position = 0; position <numbers.length ; position++) {
            boolean isTop=true;
           int currentNumber=numbers[position];
            for (int nextPosition = position+1; nextPosition <numbers.length ; nextPosition++) {
                int nextNumber=numbers[nextPosition];
                if (currentNumber<=nextNumber){
                   isTop=false;
                    break;
                }
            }
            if (isTop){
                System.out.print(currentNumber+" ");
            }
        }

    }
}


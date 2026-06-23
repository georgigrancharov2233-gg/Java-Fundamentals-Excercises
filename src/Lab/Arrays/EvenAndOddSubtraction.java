package Lab.Arrays;

import java.util.Arrays;
import java.util.Scanner;

public class EvenAndOddSubtraction {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);

        int[] numbers  =Arrays.stream(scanner.nextLine().split(" ")).mapToInt(Integer::parseInt).toArray();
        int sumEvenNumbers=0;
        int sumOddNumbers=0;

        for (int position = 0; position <=numbers.length-1 ; position++) {
            int currentNumber=numbers[position];
            if (currentNumber %2 ==0){
                sumEvenNumbers+=currentNumber;
            }else {
                sumOddNumbers+=currentNumber;
            }
        }
        System.out.println(sumEvenNumbers-sumOddNumbers);
    }
}


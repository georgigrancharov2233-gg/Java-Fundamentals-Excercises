package Lab.Arrays;

import java.util.Arrays;
import java.util.Scanner;

public class EqualArrays {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);

        int[] firstArray = Arrays.stream(scanner.nextLine().split(" ")).mapToInt(Integer::parseInt).toArray();

        int[] secondArray =Arrays.stream(scanner.nextLine().split(" ")).mapToInt(Integer::parseInt).toArray();
        int sumFirstArray=0;
        boolean isIdentical=false;
        int differentIndex=0;

        for (int i = 0; i <= firstArray.length-1 ; i++) {
            int elementFirstArray=firstArray[i];
            int elementSecondArray=secondArray[i];

            if (elementFirstArray==elementSecondArray){
                isIdentical=true;
                sumFirstArray+=elementFirstArray;

            } else {
                isIdentical=false;
                differentIndex=i;
                break;

            }

        }
        if (isIdentical){
            System.out.printf("Arrays are identical. Sum: %d",sumFirstArray);
        }else {
            System.out.printf("Arrays are not identical. Found difference at %d index.",differentIndex);
        }


    }
}

package Lab.AssociativeArrays;

import java.util.Arrays;
import java.util.Scanner;

public class Test {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);

        int[] numbers= Arrays.stream(scanner.nextLine().split(" ")).mapToInt(Integer::parseInt).filter(number->number%2!=0).toArray();
        for (int number:numbers) {
            System.out.println(number);
        }
    }
}

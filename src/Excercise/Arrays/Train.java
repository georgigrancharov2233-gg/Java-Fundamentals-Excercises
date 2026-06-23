package Excercise.Arrays;

import java.util.Scanner;

public class Train {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);

        int wagonsCount=Integer.parseInt(scanner.nextLine());

        int [] wagons=new int[wagonsCount];
        int sum=0;

        for (int position = 0; position <wagonsCount ; position++) {

            wagons[position]=Integer.parseInt(scanner.nextLine());
            sum+=wagons[position];
        }

        for (int wagon: wagons) {
            System.out.print(wagon+" ");
        }
        System.out.println();
        System.out.println(sum);
    }
}
package Excercise.DataTypesAndVariables;

import java.util.Scanner;

public class Elevator {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);

        int personsCount=Integer.parseInt(scanner.nextLine());
        int elevatorCapacity=Integer.parseInt(scanner.nextLine());

        int result=(int) Math.ceil((double) personsCount/(double) elevatorCapacity);
        System.out.println(result);
    }
}

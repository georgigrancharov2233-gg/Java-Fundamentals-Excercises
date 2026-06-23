package Excercise.Arrays;

import java.util.Arrays;
import java.util.Scanner;

public class ArrayModifier {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);

        int[] numbers = Arrays.stream(scanner.nextLine().split(" ")).mapToInt(Integer::parseInt).toArray();

        String command= scanner.nextLine();

        while (!command.equals("end")){
            String[] commandParts=command.split(" ");
            switch (commandParts[0]){
                case "swap" ->{

                    int firstNumber=Integer.parseInt(commandParts[1]);
                    int secondNumber=Integer.parseInt(commandParts[2]);
                    int temp=numbers[firstNumber];
                    numbers[firstNumber]=numbers[secondNumber];
                    numbers[secondNumber]=temp;
                    }

                case "multiply"->{
                    int firstNumber=Integer.parseInt(commandParts[1]);
                    int secondNumber=Integer.parseInt(commandParts[2]);
                    int result=numbers[firstNumber]*numbers[secondNumber];
                    numbers[firstNumber]=result;
                }
                case "decrease"->{
                    for (int index = 0; index <numbers.length ; index++) {
                        numbers[index]=numbers[index]-1;
                    }
                }
            }
            command= scanner.nextLine();
        }
        for (int index = 0; index <numbers.length ; index++) {
            System.out.print(numbers[index]);
            if (index<numbers.length-1){
                System.out.print(", ");
            }
        }
    }
}


package Excercise.Lists;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class ListOperations {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);

        List<Integer> numbers = Arrays.stream(scanner.nextLine().split(" "))
                                     .map(Integer::parseInt)
                                     .collect(Collectors.toList());

        List<String> operations = Arrays.stream(scanner.nextLine().split(" "))
                                     .collect(Collectors.toList());

        while (!operations.get(0).equals("End")){
            if (operations.get(0).equals("Add")){
                int numberToAdd=Integer.parseInt(operations.get(1));
                numbers.add(numberToAdd);
            }else if (operations.get(0).equals("Insert")){
                int numberToAdd=Integer.parseInt(operations.get(1));
                int indexToAdd=Integer.parseInt(operations.get(2));
                if (indexToAdd <0 || indexToAdd>=numbers.size()){
                    System.out.println("Invalid index");
                }else {
                    numbers.add(indexToAdd,numberToAdd);
                }
            }else if (operations.get(0).equals("Remove")){
                int indexToRemove=Integer.parseInt(operations.get(1));
                if (indexToRemove<0 || indexToRemove>=numbers.size()){
                    System.out.println("Invalid index");
                }else {
                    numbers.remove(indexToRemove);
                }
            }else if (operations.get(0).equals("Shift")){
                int shiftCount=Integer.parseInt(operations.get(2));
                if (operations.get(1).equals("left")){
                    for (int i = 0; i <shiftCount ; i++) {
                        numbers.add(numbers.get(0));
                        numbers.remove(0);
                    }
                }else if (operations.get(1).equals("right")){
                    for (int i = 0; i <shiftCount ; i++) {
                        numbers.add(0,numbers.get(numbers.size()-1));
                        numbers.remove(numbers.size()-1);
                    }

                }
            }
            operations = Arrays.stream(scanner.nextLine().split(" "))
                    .collect(Collectors.toList());
        }
        for (int number:numbers) {
            System.out.print(number+" ");
        }
    }
}

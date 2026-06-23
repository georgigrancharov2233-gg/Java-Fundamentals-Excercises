package Lab.Lists;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class ListManipulationBasics {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);

        List<Integer> numbers = Arrays.stream(scanner.nextLine().split(" "))
                                     .map(Integer::parseInt)
                                     .collect(Collectors.toList());

        String command= scanner.nextLine();

        while (!command.equals("end")){
            String[] input=command.split(" ");
            switch (input[0]){
                case "Add" -> {
                   int numberToAdd= Integer.parseInt(input[1]);
                    numbers.add(numberToAdd);
                }case "Remove"->{
                    Integer numberToRemove=Integer.valueOf(input[1]);
                    numbers.remove(numberToRemove);
                }case "Insert"->{
                    int numberToInsert=Integer.parseInt(input[1]);
                    int indexToInsert=Integer.parseInt(input[2]);
                    numbers.add(indexToInsert,numberToInsert);
                }case "RemoveAt"->{
                    int indexToRemove=Integer.parseInt(input[1]);
                    numbers.remove(indexToRemove);
                }
            }
            command= scanner.nextLine();
        }
        for (int number: numbers) {
            System.out.print(number+" ");
        }

    }
}

package Excercise.Lists;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class ChangeList {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);

        List<Integer> numbers = Arrays.stream(scanner.nextLine().split(" "))
                                     .map(Integer::parseInt)
                                     .collect(Collectors.toList());
        String command= scanner.nextLine();

        while (!command.equals("end")){
            String[] nextCommand=command.split(" ");
            if (nextCommand[0].equals("Delete")){
                int numberToDelete=Integer.parseInt(nextCommand[1]);
                numbers.removeIf(number ->number==numberToDelete);
            }else if (nextCommand[0].equals("Insert")){
                int indexToInsert=Integer.parseInt(nextCommand[2]);
                int numberToInsert=Integer.parseInt(nextCommand[1]);
                numbers.add(indexToInsert,numberToInsert);
            }
            command= scanner.nextLine();
        }
        for (int number:numbers) {
            System.out.print(number+" ");
        }
        
    }
}

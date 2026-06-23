package RegularExam;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Task_2 {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);

        List<Integer> numbers = Arrays.stream(scanner.nextLine().split(" "))
                                     .map(Integer::parseInt)
                                     .collect(Collectors.toList());

        String input= scanner.nextLine();
        while (!input.equals("END")){
            String[] currentCommand=input.split(" ");
            switch (currentCommand[0]){
                case "add"->{
                    List<Integer> numbersToAdd=new ArrayList<>();

                    for (int i = 3; i < currentCommand.length ; i++) {
                      int numberToAdd=Integer.parseInt(currentCommand[i]);
                      numbersToAdd.add(numberToAdd);
                    }
                    for (int i = numbersToAdd.size()-1; i >=0 ; i--) {
                        int currentNumber=numbersToAdd.get(i);
                        numbers.addFirst(currentNumber);
                    }
                }case "remove"->{
                        if (currentCommand[1].equals("greater")){
                            int numberToRemoveIfGreater=Integer.parseInt(currentCommand[3]);
                            numbers.removeIf(num-> num>numberToRemoveIfGreater);
                        }else if (currentCommand[1].equals("at")){
                            int index=Integer.parseInt(currentCommand[3]);
                            if (index>=0 && index<= numbers.size()-1){
                                numbers.remove(index);
                            }
                        }
                }case "replace"->{
                        int value=Integer.parseInt(currentCommand[1]);
                        int replacement=Integer.parseInt(currentCommand[2]);
                        int index=numbers.indexOf(value);
                        if (index!=-1){
                            numbers.set(index,replacement);
                        }


                }case "find"->{
                    if (currentCommand[1].equals("even")){
                        for (int i = 0; i <numbers.size() ; i++) {
                            int currentNumber=numbers.get(i);
                            if (currentNumber%2==0){
                                System.out.print(numbers.get(i));
                                if (i<numbers.size()-1){
                                    System.out.print(" ");
                                }
                            }
                        }
                        System.out.println();
                    }else if (currentCommand[1].equals("odd")){
                        for (int i = 0; i <numbers.size() ; i++) {
                            int currentNumber=numbers.get(i);
                            if (currentNumber%2!=0){
                                System.out.print(numbers.get(i));
                                if (i<numbers.size()-1){
                                    System.out.print(" ");
                                }
                            }
                        }
                        System.out.println();
                    }
                }
            }



            input= scanner.nextLine();
        }
        for (int i = 0; i <numbers.size() ; i++) {
            System.out.print(numbers.get(i));
            if (i<numbers.size()-1){
                System.out.print(", ");
        }
        }
    }
}

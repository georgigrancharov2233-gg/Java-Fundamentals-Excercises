package Excercise.Lists;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class AnonymousThreat {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);

        List<String> input  = Arrays.stream(scanner.nextLine().split(" "))
                                     .collect(Collectors.toList());

        List<String> command = Arrays.stream(scanner.nextLine().split(" "))
                                     .collect(Collectors.toList());


        while (!command.get(0).equals("3:1")){
                if (command.get(0).equals("merge")){
                    int startIndex=Integer.parseInt(command.get(1));
                    int endIndex=Integer.parseInt(command.get(2));
                    if (startIndex<0){
                        startIndex=0;
                    }
                    if (endIndex>=input.size()){
                        endIndex=input.size()-1;
                    }
                    if (startIndex>=input.size() || startIndex>endIndex){
                        continue;
                    }
                    List<String> sublistToMerge=new ArrayList<>(input.subList(startIndex,endIndex+1));
                    String mergedText=String.join("",sublistToMerge);
                    input.set(startIndex,mergedText);
                    int countToRemove=endIndex-startIndex;
                    for (int i = 0; i <countToRemove ; i++) {
                        input.remove(startIndex+1);
                    }

                }
             command = Arrays.stream(scanner.nextLine().split(" "))
                                         .collect(Collectors.toList());

        }
        System.out.println(input);


    }
}

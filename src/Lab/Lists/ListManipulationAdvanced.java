package Lab.Lists;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class ListManipulationAdvanced {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);

        List<Integer> numbers = Arrays.stream(scanner.nextLine().split(" "))
                                     .map(Integer::parseInt)
                                     .collect(Collectors.toList());

        String command= scanner.nextLine();

        while (!command.equals("end")){
          String[]arrayCommand=command.split(" ");
          switch (arrayCommand[0]){
              case "Contains"->{
                  int numberToCheck=Integer.parseInt(arrayCommand[1]);
                    if (numbers.contains(numberToCheck)){
                        System.out.println("Yes");
                    }else {
                        System.out.println("No such number");
                    }
              }case "Print"->{
                  if (arrayCommand[1].equals("even")){
                      for (int number:numbers) {
                         if (number%2==0){
                             System.out.print(number+" ");
                         }
                      }
                  }else if (arrayCommand[1].equals("odd")) {
                      for (int number : numbers) {
                          if (number % 2 != 0) {
                              System.out.print(number + " ");
                          }
                      }
                  }
                  System.out.println();
              }case "Get"->{
                  int listSum=0;
                  for (int number:numbers) {
                      listSum+=number;
                  }
                  System.out.println(listSum);
              }case "Filter"->{
                  int currentNumber=Integer.parseInt(arrayCommand[2]);
                  switch (arrayCommand[1]){
                      case "<"->{
                          for (int number:numbers) {

                              if (number<currentNumber){
                                  System.out.print(number+" ");
                              }
                          }
                          System.out.println();
                      }
                      case ">"->{
                          for (int number:numbers) {
                              if (number>currentNumber){
                                  System.out.print(number+" ");
                              }
                          }
                          System.out.println();
                      }
                      case ">="->{
                          for (int number:numbers) {
                              if (number>=currentNumber){
                                  System.out.print(number+" ");
                              }
                          }
                          System.out.println();
                      }
                      case "<="->{
                          for (int number:numbers) {
                              if (number<=currentNumber){
                                  System.out.print(number+" ");
                              }
                          }
                          System.out.println();
                      }
                  }
              }
          }
            command= scanner.nextLine();
        }
    }
}

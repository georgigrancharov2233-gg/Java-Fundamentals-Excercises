package Excercise.Lists;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class BombNumbers {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        List<Integer> numbersToDetonate = Arrays.stream(scanner.nextLine().split(" "))
                .map(Integer::parseInt)
                .collect(Collectors.toList());
        List<Integer> specialNumbers = Arrays.stream(scanner.nextLine().split(" "))
                .map(Integer::parseInt)
                .collect(Collectors.toList());
        int bombNumber = specialNumbers.get(0);
        int powerNumber = specialNumbers.get(1);
        int listSum = 0;



       while (numbersToDetonate.contains(bombNumber)){
           int bombIndex=numbersToDetonate.indexOf(bombNumber);
           int startIndex=bombIndex-powerNumber;
           if (startIndex<0){
               startIndex=0;
           }
           int endIndex=bombIndex+powerNumber;
           if (endIndex>=numbersToDetonate.size()-1){
               endIndex=numbersToDetonate.size()-1;
           }
           int countToRemove=endIndex-startIndex+1;

           for (int i = 0; i <countToRemove ; i++) {
               numbersToDetonate.remove(startIndex);
           }
       }
            for (int number : numbersToDetonate) {
                listSum += number;
            }
            System.out.print(listSum);
        }
    }


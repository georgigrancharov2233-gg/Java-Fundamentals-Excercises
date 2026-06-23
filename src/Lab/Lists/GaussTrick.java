package Lab.Lists;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class GaussTrick {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);

        List<Integer> numbers = Arrays.stream(scanner.nextLine().split(" "))
                                     .map(Integer::parseInt)
                                     .collect(Collectors.toList());

        List<Integer> newList=new ArrayList<>();

            for (int i = 0; i <numbers.size()/2 ; i++) {
             int first=numbers.get(i);
             int last=numbers.get(numbers.size()-1-i);
             newList.add(first+last);
            }
            if (numbers.size() %2 !=0){
                newList.add(numbers.get(numbers.size()/2));
            }
        for (int number:newList) {
            System.out.print(number+" ");
        }
        }

    }


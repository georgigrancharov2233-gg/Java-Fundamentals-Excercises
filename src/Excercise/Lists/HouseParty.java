package Excercise.Lists;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class HouseParty {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int commandsCount = Integer.parseInt(scanner.nextLine());


        List<String> names = new ArrayList<>();



        for (int count = 0; count < commandsCount; count++) {
            List<String> command = Arrays.stream(scanner.nextLine().split(" "))
                    .collect(Collectors.toList());
            String currentName = command.get(0);
            if (command.get(2).equals("going!")) {
                if (names.contains(currentName)){
                    System.out.printf("%s is already in the list!%n",currentName);
                }else {
                    names.add(currentName);
                }
            } else if (command.get(2).equals("not")) {
                    if (names.contains(currentName)){
                        names.remove(currentName);
                    }else {
                        System.out.printf("%s is not in the list!%n",currentName);
                    }
            }
        }
        for (String name:names) {
            System.out.println(name);
        }
    }
}

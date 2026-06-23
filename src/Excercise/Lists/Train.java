package Excercise.Lists;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Train {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        List<Integer> wagons = Arrays.stream(scanner.nextLine().split(" "))
                .map(Integer::parseInt)
                .collect(Collectors.toList());

        int maxCapacityPerWagon = Integer.parseInt(scanner.nextLine());

        String command = scanner.nextLine();
        while (!command.equals("end")) {
            String[] input = command.split(" ");
            if (input[0].equals("Add")) {
                int passengersToAdd = Integer.parseInt(input[1]);
                wagons.add(passengersToAdd);
            } else {
                int nextPassengers = Integer.parseInt(input[0]);
                for (int index = 0; index < wagons.size(); index++) {
                    int allPassengers = wagons.get(index) + nextPassengers;
                    if (allPassengers <= maxCapacityPerWagon) {
                        wagons.set(index, allPassengers);
                        break;
                    }
                }
            }
            command = scanner.nextLine();
        }
        for (int wagon : wagons) {
            System.out.print(wagon + " ");
        }
    }
}


package MoreExcercise.AssociativeArrays;

import java.util.*;

public class Ranking {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String input = scanner.nextLine();

        Map<String, String> contests = new LinkedHashMap<>();
        Map<String, Integer> users = new TreeMap<>();
        Map<String, Map<String, Integer>> contestPoints = new TreeMap<>();


        while (!input.equals("end of contests")) {
            String contestName = input.split(":")[0];
            String password = input.split(":")[1];

            contests.putIfAbsent(contestName, password);
            input = scanner.nextLine();
        }
        String secondInput = scanner.nextLine();
        while (!secondInput.equals("end of submissions")) {
            String contestName = secondInput.split("=>")[0];
            String password = secondInput.split("=>")[1];
            String username = secondInput.split("=>")[2];
            int points = Integer.parseInt(secondInput.split("=>")[3]);


            if (contests.containsKey(contestName) && contests.containsValue(password)) {
                contestPoints.putIfAbsent(username, new TreeMap<>());
                int oldPoints = contestPoints.get(username).getOrDefault(contestName, 0);

                if (oldPoints > points) {
                    contestPoints.get(username).put(contestName, oldPoints);
                } else {
                    contestPoints.get(username).put(contestName, points);
                }
            }


            secondInput = scanner.nextLine();
        }
        String bestUser = "";
        int maxPoints = 0;
        for (Map.Entry<String, Map<String, Integer>> entries : contestPoints.entrySet()) {
            int currentStudentSum = 0;
            for (int points : entries.getValue().values()) {
                currentStudentSum += points;
            }
            if (currentStudentSum > maxPoints) {
                maxPoints = currentStudentSum;
                bestUser = entries.getKey();
            }
        }
        System.out.printf("Best candidate is %s with total %s points.%n",bestUser,maxPoints);
                System.out.println("Ranking: ");
                for (Map.Entry<String, Map<String, Integer>> entry : contestPoints.entrySet()) {


                    Map<String, Integer> nestedMap = entry.getValue();

                    System.out.printf("%s%n", entry.getKey());
                    nestedMap.entrySet().stream().sorted((e1, e2) -> Integer.compare(e2.getValue(), e1.getValue())).forEach(entries -> System.out.printf("#  %s -> %d%n", entries.getKey(), entries.getValue()));
                }
    }
}


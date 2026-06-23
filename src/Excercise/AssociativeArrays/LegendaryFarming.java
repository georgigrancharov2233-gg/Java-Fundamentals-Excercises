package Excercise.AssociativeArrays;

import java.util.*;

public class LegendaryFarming {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);



        int shardsCount = 0;
        int fragmentsCount = 0;
        int motesCount = 0;


        Map<String, Integer> resourcesCount = new LinkedHashMap<>();
        resourcesCount.put("shards", 0);
        resourcesCount.put("fragments", 0);
        resourcesCount.put("motes", 0);

        boolean isLegendaryItemBought=false;
        while (!isLegendaryItemBought) {
            String line = scanner.nextLine();
            String[] input = line.toLowerCase().split(" ");
            for (int i = 0; i < input.length; i++) {
                if (i % 2 != 0) {
                    String currentResourceName = input[i];
                    int resourceToAdd = Integer.parseInt(input[i - 1]);
                    if (!resourcesCount.containsKey(currentResourceName)) {
                        resourcesCount.putIfAbsent(currentResourceName, resourceToAdd);
                    } else {
                        resourcesCount.put(currentResourceName, resourcesCount.get(currentResourceName) + resourceToAdd);
                    }

                    if (currentResourceName.equals("shards")) {
                        shardsCount += resourceToAdd;
                        if (shardsCount >= 250) {
                            System.out.println("Shadowmourne obtained!");
                            int remainingShards = shardsCount - 250;
                            resourcesCount.put(currentResourceName, remainingShards);
                            isLegendaryItemBought=true;
                           break;
                        }
                    } else if (currentResourceName.equals("fragments")) {
                        fragmentsCount += resourceToAdd;
                        if (fragmentsCount >= 250) {
                            System.out.println("Valanyr obtained!");
                            int remainingFragments = fragmentsCount - 250;
                            resourcesCount.put(currentResourceName, remainingFragments);
                            isLegendaryItemBought=true;
                            break;
                        }
                    } else if (currentResourceName.equals("motes")) {
                        motesCount += resourceToAdd;
                        if (motesCount >= 250) {
                            System.out.println("Dragonwrath obtained!");
                            int remainingMotes = motesCount - 250;
                            resourcesCount.put(currentResourceName, remainingMotes);
                            isLegendaryItemBought=true;
                            break;
                        }
                    }
                }
            }
        }
        System.out.printf("shards: %d%n", resourcesCount.get("shards"));
        System.out.printf("fragments: %d%n", resourcesCount.get("fragments"));
        System.out.printf("motes: %d%n", resourcesCount.get("motes"));

        for (Map.Entry<String, Integer> entry : resourcesCount.entrySet()) {
            if (!entry.getKey().equals("shards") && !entry.getKey().equals("fragments") && !entry.getKey().equals("motes")) {
                System.out.printf("%s: %d%n", entry.getKey(), entry.getValue());
                //materials.entrySet().forEach(entry -> System.out.printf("%s: %d\n", entry.getKey(), entry.getValue()));- подход 2 два мапа и принтиране с lambda функция
                //junks.entrySet().forEach(entry -> System.out.printf("%s: %d\n", entry.getKey(), entry.getValue()));
            }
        }
    }
}







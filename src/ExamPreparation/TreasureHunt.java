package ExamPreparation;

import java.util.*;
import java.util.stream.Collectors;

public class TreasureHunt {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);

        List<String> initialLoot  = Arrays.stream(scanner.nextLine().split("\\|"))
                                     .collect(Collectors.toList());

        boolean itemIsPresent=false;

        String command= scanner.nextLine();
        while (!command.equals("Yohoho!")){
            String[] tokens=command.split(" ");
            switch (tokens[0]){
                case "Loot"->{
                    for (int i = 1; i < tokens.length ; i++) {
                       String currentItem=tokens[i];
                       if (!initialLoot.contains(currentItem)){
                           initialLoot.addFirst(currentItem);
                       }
                    }
                }case "Drop"->{
                    int index=Integer.parseInt(tokens[1]);
                    if (index<initialLoot.size()&& index>=0){
                       String itemToAdd=initialLoot.get(index);
                       initialLoot.remove(index);
                       initialLoot.add(itemToAdd);
                    }

                }case "Steal"->{
                    int count=Integer.parseInt(tokens[1]);
                    int itemsToSteal=Math.min(count,initialLoot.size());
                    if (count>=initialLoot.size()){
                        System.out.println(String.join(", ",initialLoot));
                        initialLoot.clear();
                    }else {
                        List<String> stolenItems=new ArrayList<>();
                        int startIndex=initialLoot.size()-itemsToSteal;
                        for (int i = 0; i <itemsToSteal ; i++) {
                            stolenItems.add(initialLoot.remove(startIndex));// важно за изпита //String itemToAdd=initialLoot.removeLast;
                        }                                                   ////stolenItems.add(itemToAdd);
                        //StringBuilder sb = new StringBuilder();
                        //for (int i = stolenItems.size(); i >0 ; i--) {
                            //sb.append(stolenItems.get(i));
                        //}
                        System.out.println(String.join(", ",stolenItems));
                        }
                    }
                }

            command= scanner.nextLine();
        }if (initialLoot.size()==0){
            System.out.println("Failed treasure hunt.");
        }else {
            int totalGain=0;
            for (String item:initialLoot) {
                totalGain+=item.length();
            }
            double averageGain=totalGain*1.0/initialLoot.size();
            System.out.printf("Average treasure gain: %.2f pirate credits.",averageGain);
        }


    }
}

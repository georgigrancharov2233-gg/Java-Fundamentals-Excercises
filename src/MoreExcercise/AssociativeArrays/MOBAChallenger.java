package MoreExcercise.AssociativeArrays;

import java.util.*;

public class MOBAChallenger {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);

        String input= scanner.nextLine();

        Map<String,Map<String,Integer>>playersInfo=new LinkedHashMap<>();



        while (!input.equals("Season end")){
         String[] currentCommand=input.split(" ");
            String playerName=currentCommand[0];
            playersInfo.putIfAbsent(playerName,new LinkedHashMap<>());
            Map<String,Integer>innerMap=playersInfo.get(playerName);
         switch (currentCommand[1]){
             case "->" ->{
                 String playerPosition=currentCommand[2];
                 int playerSkill=Integer.parseInt(currentCommand[4]);
                int oldSkillPoints=playersInfo.get(playerName).getOrDefault(playerPosition,0);
                if (!innerMap.containsKey(playerPosition)){
                    innerMap.put(playerPosition,playerSkill);
                }else {
                    if (oldSkillPoints<playerSkill){
                        innerMap.put(playerPosition,playerSkill);
                    }
                }
             }case "vs"->{
                 String firstPlayer=currentCommand[0];
                 String secondPlayer=currentCommand[2];
                 if (playersInfo.containsKey(firstPlayer) && playersInfo.containsKey(secondPlayer)){
                     Map<String,Integer>player1Positions=playersInfo.get(firstPlayer);
                     Map<String,Integer>player2Positions=playersInfo.get(secondPlayer);

                     boolean hasCommonPosition=false;
                     for (String position:player1Positions.keySet()) {
                         if (player2Positions.containsKey(position)){
                             hasCommonPosition=true;
                             break;
                                 }
                             }
                     if (hasCommonPosition){
                        int firstPlayerTotalPoints=0;
                        int secondPlayerTotalPoints=0;
                         for (int points:player1Positions.values()) {
                            firstPlayerTotalPoints+=points;
                         }
                         for (int points:player2Positions.values()) {
                             secondPlayerTotalPoints+=points;
                         }
                         if (firstPlayerTotalPoints>secondPlayerTotalPoints){
                             playersInfo.remove(secondPlayer);
                         }else if (secondPlayerTotalPoints>firstPlayerTotalPoints){
                             playersInfo.remove(firstPlayer);
                         }
                     }
                         }


             }
         }

            input= scanner.nextLine();
        }

        for (Map.Entry<String,Map<String,Integer>>entry: playersInfo.entrySet()) {
            Map<String,Integer>nestedMap=entry.getValue();
            int totalPointPerPlayer=0;
            for (int points: nestedMap.values()) {
                totalPointPerPlayer+=points;
            }
            System.out.printf("%s: %d skill%n",entry.getKey(),totalPointPerPlayer);
            for (Map.Entry<String,Integer>nestedValues: nestedMap.entrySet()) {
                System.out.printf("- %s <::> %d%n",nestedValues.getKey(),nestedValues.getValue());
            }
        }
    }
}

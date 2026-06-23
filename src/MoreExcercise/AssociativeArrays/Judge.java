package MoreExcercise.AssociativeArrays;

import java.util.*;
import java.util.stream.Collectors;

public class Judge {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);

        String input=scanner.nextLine();

        Map<String,Map<String,Integer>>contestsTrack=new LinkedHashMap<>();
        Map<String,Integer>usersPoints=new LinkedHashMap<>();


        while (!input.equals("no more time")){

            String username=input.split(" -> ")[0];
            String contestName=input.split(" -> ")[1];
            int pointsFromContest=Integer.parseInt(input.split(" -> ")[2]);

            contestsTrack.putIfAbsent(contestName,new LinkedHashMap<>());
            int oldPoints=contestsTrack.get(contestName).getOrDefault(username,0);


            if (oldPoints>pointsFromContest){
                contestsTrack.get(contestName).put(username,oldPoints);
            }else {
                contestsTrack.get(contestName).put(username,pointsFromContest);
            }
            usersPoints.putIfAbsent(username,0);
            if (usersPoints.containsKey(username)){
                usersPoints.put(username,usersPoints.get(username)+pointsFromContest);
            }



           input= scanner.nextLine();
        }
        for (Map.Entry<String,Map<String,Integer>>entry: contestsTrack.entrySet()) {
            Map<String, Integer> nestedMap = new TreeMap<>(entry.getValue());
            System.out.printf("%s: %d participants%n", entry.getKey(), nestedMap.size());
            int positionInContest = 1;
            nestedMap.entrySet().stream()
                .sorted((e1, e2) -> {
                    int result = e2.getValue().compareTo(e1.getValue());
                    if (result == 0) {
                        return e1.getKey().compareTo(e2.getKey());
                    }
                    return result;
                })
                .forEach(value -> System.out.printf("%s -> %s%n", value.getKey(), value.getValue()));
            //for (Map.Entry<String, Integer> participants : nestedMap.entrySet()) {
                //System.out.printf("%d.%s <::> %d%n", positionInContest, participants.getKey(), participants.getValue());
                //positionInContest++;
           // }
        }

        List<Map.Entry<String,Integer>> sortedStandings=usersPoints.entrySet().stream().sorted((e1,e2)->{
            int result =Integer.compare(e2.getValue(), e1.getValue());
            if (result==0) {
                result = e1.getKey().compareTo(e2.getKey());
            }
            return result;
            })
                .collect(Collectors.toList());
        int standingsPosition=1;
            System.out.printf("Individual standings:%n");
            for (Map.Entry<String,Integer>standings: sortedStandings) {
                System.out.printf("%d. %s -> %d%n",standingsPosition,standings.getKey(),standings.getValue());
                standingsPosition++;
            }
    }
}


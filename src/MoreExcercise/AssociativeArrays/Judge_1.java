package MoreExcercise.AssociativeArrays;

import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;

public class Judge_1 {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);

        String input=scanner.nextLine();
        Map<String,String>listOfContests=new TreeMap<>();
        Map<String, Integer>pointsFromContests=new TreeMap<>();
        Map<String,Integer>individualStandings=new TreeMap<>();


        while (!input.equals("no more time")){
            String name=input.split(" -> ")[0];
            String contest=input.split(" -> ")[1];
            int currentPoints=Integer.parseInt(input.split(" -> ")[2]);

            listOfContests.putIfAbsent(name,contest);
            pointsFromContests.putIfAbsent(name,currentPoints);
            individualStandings.putIfAbsent(name,currentPoints);
            if (!listOfContests.get(name).equals(contest)){
                individualStandings.put(name,individualStandings.get(name)+currentPoints);
            }
            int oldPoints=pointsFromContests.getOrDefault(name,0);
            if (oldPoints<currentPoints){
                pointsFromContests.replace(contest,oldPoints,currentPoints);
            }
            input= scanner.nextLine();
        }
    }
}

package Excercise.AssociativeArrays;

import java.util.*;

public class ForceBook {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String input = scanner.nextLine();

        Map<String, List<String>> sideUsers = new LinkedHashMap<>();

        while (!input.equals("Lumpawaroo")) {

            if (input.contains(" | ")) {
                String[] tokens = input.split(" \\| ");
                String forceSide = tokens[0];
                String forceUser = tokens[1];
                sideUsers.putIfAbsent(forceSide, new ArrayList<>());
                boolean userExists=false;
                for (List<String> list : sideUsers.values()) {
                    if (list.contains(forceUser)) {
                        userExists = true;
                        break;
                    }
                }
                if (!userExists){
                    sideUsers.get(forceSide).add(forceUser);
                }
    }else if (input.contains(" -> ")){
                String[] tokens=input.split(" -> ");
                String forceUser=tokens[0];
                String forceSide=tokens[1];
                sideUsers.putIfAbsent(forceSide, new ArrayList<>());
                boolean userExists=false;
                for (List<String> list:sideUsers.values()){
                    if (list.contains(forceUser)){
                        userExists=true;
                       list.remove(forceUser);
                       sideUsers.get(forceSide).add(forceUser);
                        break;
                    }
                }
                if (!userExists){
                    sideUsers.get(forceSide).add(forceUser);
                }

                System.out.printf("%s joins the %s side!%n",forceUser,forceSide);
            }

            input= scanner.nextLine();

        }
        for (Map.Entry<String,List<String>>entry:sideUsers.entrySet()) {
            List<String> names=entry.getValue();
            if (names.size()>0){
                System.out.printf("Side: %s, Members: %d%n",entry.getKey(),names.size());
                for (String name:names) {
                    System.out.printf("! %s%n",name);
                }
            }
        }
    }
}


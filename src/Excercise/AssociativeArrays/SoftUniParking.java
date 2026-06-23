package Excercise.AssociativeArrays;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class SoftUniParking {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);

        int commandCounter=Integer.parseInt(scanner.nextLine());
        Map<String,String> parkingRegister=new LinkedHashMap<>();


        for (int i = 0; i <commandCounter ; i++) {
            String[] nextCommand= scanner.nextLine().split(" ");
            String status=nextCommand[0];
            String username=nextCommand[1];


            switch (status){
                case "register"->{
                    String plateNumber=nextCommand[2];
                    if (!parkingRegister.containsKey(username)){
                        parkingRegister.put(username,plateNumber);
                        System.out.printf("%s registered %s successfully%n",username,plateNumber);
                    }else {
                        System.out.printf("ERROR: already registered with plate number %s%n",parkingRegister.get(username));
                    }
                }
                case "unregister"->{
                    if (!parkingRegister.containsKey(username)){
                        System.out.printf("ERROR: user %s not found%n",username);
                    }else {
                        parkingRegister.remove(username);
                        System.out.printf("%s unregistered successfully%n",username);
                    }
                }
            }

        }
        for (Map.Entry<String,String>entry:parkingRegister.entrySet()) {
            System.out.printf("%s => %s%n",entry.getKey(),entry.getValue());
        }
    }
}

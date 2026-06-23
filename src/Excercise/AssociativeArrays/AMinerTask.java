package Excercise.AssociativeArrays;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class AMinerTask {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);

        String resource= scanner.nextLine();

        Map<String, Integer> minersDiary=new LinkedHashMap<>();

        while (!resource.equals("stop")){
            int resourceQuantity=Integer.parseInt(scanner.nextLine());
            minersDiary.putIfAbsent(resource,0);
            minersDiary.put(resource,minersDiary.get(resource)+resourceQuantity);


            resource= scanner.nextLine();
        }
        for (Map.Entry<String,Integer>entry: minersDiary.entrySet()) {
            System.out.printf("%s -> %d%n",entry.getKey(),entry.getValue());
        }

    }
}

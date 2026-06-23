package Excercise.AssociativeArrays;

import java.util.*;

public class Courses {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);

        String input= scanner.nextLine();

        Map<String, List<String>> studentsNames=new LinkedHashMap<>();
        Map<String,Integer> studentCounter=new LinkedHashMap<>();

        while (!input.equals("end")){
            String[] information=input.split(" : ");
            String courseName=information[0];
            String studentName=information[1];

                studentsNames.putIfAbsent(courseName,new ArrayList<>());
                studentsNames.get(courseName).add(studentName);


            studentCounter.putIfAbsent(courseName,0);
            studentCounter.put(courseName,+1);

            input= scanner.nextLine();
        }

        for (Map.Entry<String,List<String>>entry: studentsNames.entrySet()) {
            String courseName=entry.getKey();
            List<String>studentNames=entry.getValue();
            System.out.printf("%s: %d%n",courseName,studentNames.size());
            for (String name:studentNames) {
                System.out.printf("-- %s%n",name);
            }
            //studentNames.forEach(name -> System.out.printf("-- %s%n",name));


        }
    }
}

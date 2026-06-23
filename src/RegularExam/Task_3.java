package RegularExam;

import java.util.Scanner;

public class Task_3 {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);

        String password= scanner.nextLine();

        StringBuilder sb=new StringBuilder();

        String input= scanner.nextLine();
        int freezeCount=0;


        while (!input.equals("Error")){
            String[] currentCommand= input.split(" ");
            boolean attemptisFailed=false;
            if (freezeCount>0){
                freezeCount--;
                if (!input.equals("ERROR")){
                    input= scanner.nextLine();
                    continue;
                }
            }
            switch (currentCommand[0]){
                case "Infuse"->{
                    String characters=currentCommand[1];
                    sb.append(characters);
                }case "Transpose"->{
                    int firstIndex=Integer.parseInt(currentCommand[1]);
                    int secondIndex=Integer.parseInt(currentCommand[2]);
                    if (firstIndex>=0 && secondIndex<sb.length()){
                        char char1=sb.charAt(firstIndex);
                        char char2=sb.charAt(secondIndex);
                        sb.setCharAt(firstIndex,char2);
                        sb.setCharAt(secondIndex,char1);
                    }else {
                        System.out.println("Failed attempt to unlock the treasure");
                        attemptisFailed=true;

                    }
                }case "Retrace"->{
                    int index=Integer.parseInt(currentCommand[1]);
                    String part=sb.substring(0,index+1);
                    String reversed=new StringBuilder(part).reverse().toString();
                    sb.replace(0,index+1,reversed);
                    //StringBuilder substring=new StringBuilder();

                    //for (int i = index; i>=0; i--) {
                        //char currentChar=sb.charAt(i);
                        //substring.append(currentChar);
                        //sb.deleteCharAt(i);
                    //}
                    //sb.insert(0,substring);
                }case "Destroy"->{
                String charToDestroy=currentCommand[1];
                char letterToRemove=charToDestroy.charAt(0);
                boolean characterIsFound=false;
                    for (int i = sb.length()-1; i >=0 ; i--) {
                        if (sb.charAt(i)==letterToRemove){
                            characterIsFound=true;
                            sb.deleteCharAt(i);
                        }
                    }
                    if (!characterIsFound){
                        System.out.printf("Character %c is invalid%n",letterToRemove);
                    }
                }case "Freeze"->{
                    freezeCount=2;
                    input= scanner.nextLine();
                    continue;
                }
            }

            if (!attemptisFailed){
                System.out.println(sb);
            }
            if (sb.toString().equals(password)){
                System.out.println("The Golden Treasure has been unlocked!");
                return;
            }
            input= scanner.nextLine();
        }
        if (!sb.toString().equals(password)){
            System.out.printf("The string %s does not match the password %s!",sb,password);
        }
    }
}

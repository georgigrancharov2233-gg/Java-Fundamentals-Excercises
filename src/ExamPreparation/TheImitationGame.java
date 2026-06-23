package ExamPreparation;

import java.util.Scanner;

public class TheImitationGame {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);

        StringBuilder message=new StringBuilder(scanner.nextLine());

        String input= scanner.nextLine();

        while (!input.equals("Decode")){
            String[] currentCommand=input.split("\\|");
            switch (currentCommand[0]){
                case "Move"->{
                    int lettersToMove=Integer.parseInt(currentCommand[1]);
                    String stringToMove= message.substring(0,lettersToMove);// -> правим substring от индекс 0, до индекс lettersToMove
                    message.delete(0,lettersToMove);// изтриваме частта, която искаме да преместим
                    message.append(stringToMove);// залепяме към края на стринг билдера символите, които преди това сме получили
                }case "Insert"->{
                    int index=Integer.parseInt(currentCommand[1]);
                    String  value=(currentCommand[2]);
                    message.insert(index,value);// инсъртваме преди индекса който сме задали стойността която подаваме
                }case "ChangeAll"->{
                    String substring=currentCommand[1];
                    String replacement=currentCommand[2];
                    int index=0;
                    while ((index=message.indexOf(substring,index))!=-1){//започва да търси на кой индекс се намира стойността на събстринга като започва от номера на индекса който сме подали
                        message.replace(index, index+substring.length(),replacement);
                        index+=replacement.length();

                    }
                }

            }
            input= scanner.nextLine();
        }
        System.out.printf("The decrypted message is: %s",message);


    }
}

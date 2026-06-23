package Excercise.TextProcessing;

import java.util.Scanner;

public class ValidUsernames {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);

        String [] names=scanner.nextLine().split(", ");


        for (int i = 0; i < names.length ; i++) {
           String currentName=names[i];
            boolean usernameIsValid=true;
           if (currentName.length()>=3 && currentName.length()<=16){
               for (int j = 0; j <currentName.length() ; j++) {
                   char symbol=currentName.charAt(j);
                   if (!Character.isLetterOrDigit(symbol) && symbol!='-' && symbol!='_'){
                       usernameIsValid=false;
                       break;
                   }
               }
               if (usernameIsValid){
                   System.out.println(currentName);
           }

           }
        }
    }
}


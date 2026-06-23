package Lab.TextProcessing;

import java.util.Scanner;

public class DigitsLettersAndOther {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);

        String line = scanner.nextLine();


        StringBuilder sbDigits=new StringBuilder();
        StringBuilder sbLetters=new StringBuilder();
        StringBuilder sbOthers=new StringBuilder();

        for (int i = 0; i <line.length() ; i++) {
            char symbol=line.charAt(i);

            if (Character.isDigit(symbol)){
                sbDigits.append(symbol);
            }else if (Character.isLetter(symbol)){
                sbLetters.append(symbol);
            }else {
                sbOthers.append(symbol);
            }
        }
        System.out.println(sbDigits);
        System.out.println(sbLetters);
        System.out.println(sbOthers);



      //  String digits="";
      //  String letters="";
      //  String others="";

      //  for (int i = 0; i <line.length() ; i++) {
       //    char symbol=line.charAt(i);

      //     if (Character.isDigit(symbol)){
      //          digits+=""+symbol;
      //     }else if (Character.isLetter(symbol)){
      //          letters+=""+symbol;
      //     }else {
      //         others+=""+symbol;
     //      }
     //   }
    //    System.out.println(digits);
     //   System.out.println(letters);
     //      System.out.println(others);
    }
}

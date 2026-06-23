package Excercise.TextProcessing;

import java.util.Scanner;

public class LettersChangeNumbers {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);

        String input= scanner.nextLine(); //"A12b s17G"

        String[] tokens=input.split("\\s+");//["A12b", "s17G"]

        double result=0;

        for (String token:tokens) {
            //всеки един тоукън има {letter}{число}{letter}"
            double modifiedNumber=getModifiedNumber(token);
            result+=modifiedNumber;

        }
        System.out.printf("%.2f",result);


    }
            //метода връща модифицираното число от тоукъна
            //модифицираме спрямо буквата преди числото
    private static double getModifiedNumber(String token) {
        //всеки един тоукън има {letter}{число}{letter}"

        char firstChar=token.charAt(0);//'A'
        char lastChar=token.charAt(token.length()-1);//'b'

        double number=Double.parseDouble(token.replace(firstChar,' ').replace(lastChar,' ').trim());

       // double number=Double.parseDouble(token.substring(1,token.length()-1));

        //започваме да модифицираме
        if (Character.isUpperCase(firstChar)){
            //имаме главна буква
            //АСКИ кода на галвните букви започва от 65('А") и свършват на 90('Z')
            //за да намерим позицията трябва да извадим от АСКИ кода -64
            int positionUpperCase=firstChar-64;// това е позицията на буквата в английската азбука
            number/=positionUpperCase;
        }else {
            //ako имаме малка буква
            //АСКИ кода на малките букви започва от 97('а") и свършват на 122('z')
            //за да намерим позицията трябва да извадим от АСКИ кода -96
            int positionLowerCase=firstChar-96;
            number*=positionLowerCase;
        }
        //втора модификация-> модифицираме спрямо буквата след числото.
        if (Character.isUpperCase(lastChar)){
            int positionUpperCase=lastChar-64;
            number-=positionUpperCase;

        } else if (Character.isLowerCase(lastChar)){
            int positionLowerCase=lastChar-96;
            number+=positionLowerCase;
        }
        return number;

    }
}

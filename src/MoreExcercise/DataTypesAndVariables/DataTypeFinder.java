package MoreExcercise.DataTypesAndVariables;

import java.util.Scanner;

public class DataTypeFinder {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);

        String input= scanner.nextLine();
        String datatype="";

        while (!input.equals("END")){
            if (input.equals("true") || input.equals("false")){
                datatype="boolean";
                System.out.printf("%s is %s type%n",input,datatype);
            }else if (isInteger(input)){
                System.out.printf("%s is integer type%n",input);
            } else if (isDouble(input)) {
                System.out.printf("%s is floating point type%n",input);
            } else if (input.length() == 1) {
                datatype = "character";
                System.out.printf("%s is %s type%n", input, datatype);
            } else {
                datatype = "string";
                System.out.printf("%s is %s type%n", input, datatype);
            }
            input= scanner.nextLine();
        }
    }
    public static boolean isInteger(String text){
        try {
            Integer.parseInt(text);
            return true;
        }catch (NumberFormatException e){
            return false;
        }

    }

    public static boolean isDouble(String text){
        try {
            Double.parseDouble(text);
            return true;
        }catch (NumberFormatException e){
            return false;
        }
    }
}

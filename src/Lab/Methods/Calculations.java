package Lab.Methods;

import java.util.Scanner;

public class Calculations {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);

        String command= scanner.nextLine();
        int a=Integer.parseInt(scanner.nextLine());
        int b=Integer.parseInt(scanner.nextLine());

        executesCommand(command,a,b);

    }
    public static void executesCommand(String command,int firstNumber, int secondNumber){
        switch (command){
            case "add"->{
                int result=firstNumber+secondNumber;
                System.out.println(result);
            } case "multiply"->{
                int result=firstNumber*secondNumber;
                System.out.println(result);
            }case "subtract"->{
                int result=firstNumber-secondNumber;
                System.out.println(result);
            }case "divide"->{
                int result=firstNumber/secondNumber;
                System.out.println(result);
            }
        }
    }
}

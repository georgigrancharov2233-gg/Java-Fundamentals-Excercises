package Lab.Methods;

import java.util.Scanner;

public class MathOperations {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);

        int firstNumber=Integer.parseInt(scanner.nextLine());
        String operator= scanner.nextLine();
        int secondNumber=Integer.parseInt(scanner.nextLine());

        System.out.println(calculate(firstNumber,operator,secondNumber));

    }
    public static int calculate(int firstNum, String operator, int secondNum){
        int result=0;
        switch (operator){
            case "/"-> result=firstNum/secondNum;
            case "*"-> result=firstNum*secondNum;
            case "+"-> result=firstNum+secondNum;
            case "-"-> result=firstNum-secondNum;
            }
            return result;
        }
    }


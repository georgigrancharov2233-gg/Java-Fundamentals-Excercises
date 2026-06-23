package Lab.Methods;

import java.util.Scanner;

public class MathPower {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);

        int number=Integer.parseInt(scanner.nextLine());
        int power=Integer.parseInt(scanner.nextLine());
        System.out.printf("%.0f", powersNumber(number,power));
    }

    public static double powersNumber(int number,int power){
        double result=Math.pow(number,power);
       return result;
    }
}

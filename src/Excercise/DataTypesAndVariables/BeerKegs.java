package Excercise.DataTypesAndVariables;

import java.util.Scanner;

public class BeerKegs {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);

        int numberOfKegs=Integer.parseInt(scanner.nextLine());
        double biggestKegVolume=0;
        String biggestKeg="";

        for (int i = 1; i <=numberOfKegs ; i++) {
            String model= scanner.nextLine();
            float radius=Float.parseFloat(scanner.nextLine());
            int height=Integer.parseInt(scanner.nextLine());
            double currentKegVolume=Math.PI* Math.pow(radius,2)*height;

            if (currentKegVolume>biggestKegVolume){
                biggestKegVolume=currentKegVolume;
                biggestKeg=model;
            }
        }
        System.out.println(biggestKeg);
    }
}

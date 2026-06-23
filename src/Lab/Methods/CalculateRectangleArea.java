package Lab.Methods;

import java.util.Scanner;

public class CalculateRectangleArea {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);

        int a=Integer.parseInt(scanner.nextLine());
        int b=Integer.parseInt(scanner.nextLine());


        System.out.println(calculateRectangleArea(a,b));



    }
    public static int calculateRectangleArea(int width, int height){
        int  area=width*height;
        return area;
    }
}

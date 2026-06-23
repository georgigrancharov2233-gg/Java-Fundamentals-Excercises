package Lab.Methods;

import java.util.Scanner;

public class RepeatString {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);

        String text= scanner.nextLine();
        int count=Integer.parseInt(scanner.nextLine());
        printsText(text,count);


    }
    public static void printsText(String text,int count){
        for (int i = 1; i <=count ; i++) {
            System.out.print(text);
        }
    }

}

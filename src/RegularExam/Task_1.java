package RegularExam;

import java.util.Scanner;

public class Task_1 {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);


        double moneyPerSearch=Double.parseDouble(scanner.nextLine());
        double totalMoneyEarned=0;
        int userCounter=0;

        int usersCount=Integer.parseInt(scanner.nextLine());
        for (int i = 0; i <usersCount ; i++) {
            int numberOfSearches=Integer.parseInt(scanner.nextLine());
            userCounter++;
            double moneyPerUser=moneyPerSearch*numberOfSearches;
            if (numberOfSearches>5){
                moneyPerUser=moneyPerUser*2;

            }if (userCounter%3==0){
                moneyPerUser=moneyPerUser*3;
            }
            if (numberOfSearches==1){
                moneyPerUser=0;
            }

            totalMoneyEarned+=moneyPerUser;
        }
        System.out.printf("Total money earned: %.2f",totalMoneyEarned);
    }
}

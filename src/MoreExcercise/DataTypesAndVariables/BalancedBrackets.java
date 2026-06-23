package MoreExcercise.DataTypesAndVariables;

import java.util.Scanner;

public class BalancedBrackets {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);

        int n=Integer.parseInt(scanner.nextLine());
        boolean isOpen=false;
        boolean isBalanced=true;

        for (int i = 1; i <=n ; i++) {
            String currentString= scanner.nextLine();
            if (currentString.equals("(")){
                if (isOpen){
                    isBalanced=false;
                }
                isOpen=true;
            }else if (currentString.equals(")")){
                if (!isOpen){
                    isBalanced=false;
                }
                isOpen=false;
            }
        }
        if (isBalanced && !isOpen){
            System.out.println("BALANCED");
        }else {
            System.out.println("UNBALANCED");
        }
    }
}

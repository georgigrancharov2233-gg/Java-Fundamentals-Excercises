package Lab.Methods;

import java.util.Scanner;

public class PrintingTriangle {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);

        int input=Integer.parseInt(scanner.nextLine());

        for (int currentRow = 1; currentRow <=input ; currentRow++) {
            printsTriangle(1,currentRow);
        }
        for (int currentRow = input-1; currentRow >=1 ; currentRow--) {
            printsTriangle(1,currentRow);
        }



    }

    public static void printsTriangle(int start, int end){
        for (int currentNumber = start; currentNumber <=end; currentNumber++) {
            System.out.print(currentNumber+ " ");
            }
             System.out.println();


        }
    }


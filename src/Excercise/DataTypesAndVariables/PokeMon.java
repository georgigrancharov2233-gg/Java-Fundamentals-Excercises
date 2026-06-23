package Excercise.DataTypesAndVariables;

import java.util.Scanner;

public class PokeMon {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);

        int N=Integer.parseInt(scanner.nextLine());
        int M=Integer.parseInt(scanner.nextLine());
        int Y=Integer.parseInt(scanner.nextLine());
        short targetsPokedCount=0;
        int pokePower=N;

        while (pokePower>=M){
            targetsPokedCount++;
            pokePower=pokePower-M;
            if (pokePower==N/2 && Y!=0){
                pokePower=pokePower/Y;
            }
        }
        System.out.println(pokePower);
        System.out.println(targetsPokedCount);
    }
}

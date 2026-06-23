package Lab.AssociativeArrays;

import java.util.Arrays;
import java.util.Scanner;

public class WordFilter {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);

        String[] words= Arrays.stream(scanner.nextLine().split(" ")).filter(word->word.length()%2==0).toArray(String[]::new);


        for (String word:words) {
            System.out.println(word);
        }














        //String[] words=scanner.nextLine().split(" ");

        //for (String word:words) {
            //if (word.length()%2==0){
                //System.out.println(word);
            }
        }



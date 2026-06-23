package Excercise.TextProcessing;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class ExtractFile {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);

        String[]  input=scanner.nextLine().split("\\\\");

        String fileLocation=input[input.length-1];
        String[] newArray=fileLocation.split("\\.");

        String fileName=newArray[0];
        String fileExtension=newArray[newArray.length-1];

        System.out.printf("File name: %s%n",fileName);
        System.out.printf("File extension: %s",fileExtension);
    }
}

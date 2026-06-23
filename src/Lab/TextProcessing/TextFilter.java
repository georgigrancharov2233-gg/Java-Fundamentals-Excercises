package Lab.TextProcessing;

import java.util.Scanner;

public class TextFilter {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);

        String[] forbiddenWords= scanner.nextLine().split(", ");

        String text= scanner.nextLine();

        for (String forbiddenWOrd:forbiddenWords) {
            String replacement="*".repeat(forbiddenWOrd.length());

            text=text.replaceAll(forbiddenWOrd,replacement);
        }
        System.out.println(text);
    }
}

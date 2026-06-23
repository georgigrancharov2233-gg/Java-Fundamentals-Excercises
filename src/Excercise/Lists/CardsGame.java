package Excercise.Lists;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class CardsGame {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        List<Integer> firstPlayerDeck = Arrays.stream(scanner.nextLine().split(" "))
                .map(Integer::parseInt)
                .collect(Collectors.toList());

        List<Integer> secondPlayerDeck = Arrays.stream(scanner.nextLine().split(" "))
                .map(Integer::parseInt)
                .collect(Collectors.toList());

        String winningPlayer="";
        int firstPlayerDeckSum=0;
        int secondPlayerDeckSum=0;
        int winningDeck=0;

        while (firstPlayerDeck.size() != 0 && secondPlayerDeck.size() != 0) {

            int firstPLayerHand = firstPlayerDeck.getFirst();
            int secondPlayerHand = secondPlayerDeck.getFirst();

            if (firstPLayerHand == secondPlayerHand) {
                firstPlayerDeck.remove(0);
                secondPlayerDeck.remove(0);
            } else if (firstPLayerHand > secondPlayerHand) {
                firstPlayerDeck.add(firstPLayerHand);
                firstPlayerDeck.add(secondPlayerHand);
                secondPlayerDeck.remove(0);
                firstPlayerDeck.remove(0);
            } else {
                secondPlayerDeck.add(secondPlayerHand);
                secondPlayerDeck.add(firstPLayerHand);
                firstPlayerDeck.remove(0);
                secondPlayerDeck.remove(0);

            }
        }
        for (int card:firstPlayerDeck) {
            firstPlayerDeckSum+=card;
        }
        for (int card:secondPlayerDeck) {
            secondPlayerDeckSum+=card;
        }
            if (firstPlayerDeck.size()==0){
                winningPlayer="Second player";
                winningDeck=secondPlayerDeckSum;
            }else {
                winningPlayer="First player";
                winningDeck=firstPlayerDeckSum;
            }

        System.out.printf("%s wins! Sum: %d",winningPlayer,winningDeck);
    }
}

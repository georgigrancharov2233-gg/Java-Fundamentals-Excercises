package Lab.AssociativeArrays;

import java.util.*;
import java.util.stream.Collectors;

public class CountRealNumbers {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);

        List<Double> numbers  = Arrays.stream(scanner.nextLine().split(" "))
                                     .map(Double::parseDouble)
                                     .collect(Collectors.toList());

        Map<Double,Integer> numberOccurrences=new TreeMap<>();

        for (double number : numbers) {

            //домомента не сме срещали числото, слагаме 1 защото е първото срещане
            //numberOccurrences.putIfAbsent(number,1);
            if (!numberOccurrences.containsKey(number)) {
                numberOccurrences.put(number, 1);
            } else {
                int currentOccurrences = numberOccurrences.get(number);
                //метода get връща СТОЙНОСТТА(value), която е срещу сключа, който задаваме в скобите, ако добавим +1 така дефакто увеличаваме бройката с 1.
                numberOccurrences.put(number, currentOccurrences + 1);
                // може и numberOccurrences.put(number,numberOccurrences.get(number)+1);
            }
        }
            for (Map.Entry<Double, Integer> entry:numberOccurrences.entrySet()) {
                //entry- съхранява се целия запис
                //entry.getKey-> получаваме нашия ключ
                //entry.getValue->получаваме нашата стойност
                System.out.printf("%.0f -> %d%n",entry.getKey(),entry.getValue());
            }

        }
    }


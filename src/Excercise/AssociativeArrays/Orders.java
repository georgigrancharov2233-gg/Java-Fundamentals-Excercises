package Excercise.AssociativeArrays;

import java.util.*;

public class Orders {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);

        String line= scanner.nextLine();
        Map<String,Integer>drinksQuantity=new LinkedHashMap<>();
        Map<String,Double>drinksPrice=new LinkedHashMap<>();
        Map<String, Double> resultMap=new LinkedHashMap<>();


        while (!line.equals("buy")){
            String[] productInfo=line.split(" ");
            String productName=productInfo[0];
            double productPrice=Double.parseDouble(productInfo[1]);
            int productQuantity=Integer.parseInt(productInfo[2]);

                drinksQuantity.putIfAbsent(productName,0);
                drinksQuantity.put(productName,drinksQuantity.get(productName)+productQuantity);
                drinksPrice.putIfAbsent(productName,0.0);
                drinksPrice.put(productName,productPrice);


            double totalPrice=drinksQuantity.get(productName)*drinksPrice.get(productName);
            resultMap.putIfAbsent(productName,0.0);
            resultMap.put(productName,totalPrice);


            line=scanner.nextLine();
        }
        for (Map.Entry<String,Double>entry: resultMap.entrySet()) {
            System.out.printf("%s -> %.2f%n",entry.getKey(),entry.getValue());
        }
    }
}

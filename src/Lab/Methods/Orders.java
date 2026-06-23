package Lab.Methods;

import java.util.Scanner;

public class Orders {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);

        String product= scanner.nextLine();

        int productQuantity=Integer.parseInt(scanner.nextLine());

        calculatesTotalPrice(product,productQuantity);


    }
    public static void calculatesTotalPrice (String product, int quantity){
        double price=0;
        switch (product){
            case "coffee"-> price=1.5;
            case "water"->price=1.0;
            case "coke"-> price=1.4;
            case "snacks"->price=2.0;
        }
        double totalPrice=price*quantity;
        System.out.printf("%.2f",totalPrice);
    }
}

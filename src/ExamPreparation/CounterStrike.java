package ExamPreparation;

import java.util.Scanner;

public class CounterStrike {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);


        int initialEnergy=Integer.parseInt(scanner.nextLine());
        String distance= scanner.nextLine();
        int wonBattles=0;
        boolean energyIsEnough=true;

        while (!distance.equals("End of battle")){
            int enemyDistance=Integer.parseInt(distance);
            if (initialEnergy>=enemyDistance) {
                initialEnergy -= enemyDistance;
                wonBattles++;
                if (wonBattles % 3 == 0) {
                    initialEnergy += wonBattles;
                }
            }else {
                energyIsEnough=false;
                break;
            }
            distance= scanner.nextLine();
        }
         if (distance.equals("End of battle")){
            System.out.printf("Won battles: %d. Energy left: %d",wonBattles,initialEnergy);
        }else {
             System.out.printf("Not enough energy! Game ends with %d won battles and %d energy",wonBattles,initialEnergy);
         }
    }
}

package ExamPreparation;

import java.util.*;

public class NeedForSpeed {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);

        int numberOfCars=Integer.parseInt(scanner.nextLine());
        String command = scanner.nextLine();

        Map<String,Integer> fuelCars=new LinkedHashMap<>();
        Map<String,Integer>mileageCars=new LinkedHashMap<>();

        for (int i = 0; i<numberOfCars ; i++) {
            String carName=command.split("\\|")[0];
            int mileage=Integer.parseInt(command.split("\\|")[1]);
            int fuel=Integer.parseInt(command.split("\\|")[2]);
            fuelCars.put(carName,fuel);
            mileageCars.put(carName,mileage);

            command= scanner.nextLine();
        }



        while (!command.equals("Stop")){
            String action=command.split(" : ")[0];
            String car=command.split(" : ")[1];

            switch (action){
                case "Drive"->{
                    int distance=Integer.parseInt(command.split(" : ")[2]);
                    int fuel=Integer.parseInt(command.split(" : ")[3]);
                if (fuelCars.get(car)<fuel){
                    System.out.println("Not enough fuel to make that ride");
                    }else {
                    int newMileage=mileageCars.get(car)+distance;
                    int newFuel=fuelCars.get(car)-fuel;
                    mileageCars.replace(car,mileageCars.get(car),newMileage);
                    fuelCars.replace(car,fuelCars.get(car),newFuel);
                    System.out.printf("%s driven for %d kilometers. %d liters of fuel consumed.%n",car,distance,fuel);
                    if (mileageCars.get(car)>=100000){
                        System.out.printf("Time to sell the %s!%n",car);
                        fuelCars.remove(car);
                        mileageCars.remove(car);
                    }
                }
                }case "Refuel"->{
                    int fuel=Integer.parseInt(command.split(" : ")[2]);
                    if (fuel+fuelCars.get(car)==75){
                        fuelCars.replace(car,fuelCars.get(car),75);
                        System.out.printf("%s refueled with %d liters%n",car,fuel);
                    }else if (fuel+fuelCars.get(car)>75){
                        int litersToRefuel=75-fuelCars.get(car);
                        fuelCars.replace(car,fuelCars.get(car),75);
                        System.out.printf("%s refueled with %d liters%n",car,litersToRefuel);
                    }else if (fuel+fuelCars.get(car)<75){
                        int newFuel=fuel+fuelCars.get(car);
                        fuelCars.replace(car,fuelCars.get(car),newFuel);
                        System.out.printf("%s refueled with %d liters%n",car,fuel);
                    }
                }case "Revert" ->{
                    int kilometers=Integer.parseInt(command.split(" : ")[2]);
                    int newMileage=mileageCars.get(car)-kilometers;
                    if (newMileage<=10000){
                        newMileage=10000;
                        mileageCars.replace(car,mileageCars.get(car),newMileage);
                    }else {
                        mileageCars.replace(car,mileageCars.get(car),newMileage);
                        System.out.printf("%s mileage decreased by %d kilometers%n",car,kilometers);
                    }

                }
            }
            command= scanner.nextLine();
        }
        for (Map.Entry<String, Integer>entry: mileageCars.entrySet()){
            String car=entry.getKey();
            int fuel=fuelCars.get(car);
            System.out.printf("%s -> Mileage: %d kms, Fuel in the tank: %d lt.%n",entry.getKey(),entry.getValue(),fuel);
        }
    }
}

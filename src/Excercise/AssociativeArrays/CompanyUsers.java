package Excercise.AssociativeArrays;

import java.util.*;

public class CompanyUsers {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);

        String input= scanner.nextLine();

        Map<String, List> companyIds=new LinkedHashMap<>();

        while (!input.equals("End")){
            String companyName=input.split(" -> ")[0];
            String employeeID=input.split(" -> ")[1];
            companyIds.putIfAbsent(companyName,new ArrayList<>());
            if (!companyIds.get(companyName).contains(employeeID)){
                companyIds.get(companyName).add(employeeID);
            }




            input= scanner.nextLine();
        }
        for (Map.Entry<String,List>entry: companyIds.entrySet()) {
            List<String>ids=entry.getValue();
            System.out.printf("%s%n",entry.getKey());
            ids.forEach(employee-> System.out.printf("-- %s%n",employee));
        }
    }
}

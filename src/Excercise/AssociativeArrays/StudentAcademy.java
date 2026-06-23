package Excercise.AssociativeArrays;

import java.util.*;

public class StudentAcademy {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int lineCount = Integer.parseInt(scanner.nextLine());

        Map<String, List> studentGrades = new LinkedHashMap<>();

        for (int i = 0; i < lineCount; i++) {
            String currentName = scanner.nextLine();
            double currentGrade = Double.parseDouble(scanner.nextLine());

            studentGrades.putIfAbsent(currentName, new ArrayList<>());
            studentGrades.get(currentName).add(currentGrade);

        }
        for (Map.Entry<String, List> entry : studentGrades.entrySet()) {
            List<Double> grades = entry.getValue();
            int studentGradesCount = grades.size();
            double studentTotalGrade = 0;

            for (Double grade : grades) {
                studentTotalGrade += grade;
            }
            double avgStudentGrade = studentTotalGrade / studentGradesCount;

            if (avgStudentGrade >= 4.5) {
                System.out.printf("%s -> %.2f%n", entry.getKey(), avgStudentGrade);
            }
        }
    }
}

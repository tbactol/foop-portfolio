import java.util.Scanner;

public class Bactol{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        System.out.print("Name: ");
        String name = input.nextLine();
        System.out.print("Written Work: ");
        double writtenwork = input.nextDouble();
        System.out.print("Performance Task: ");
        double performancetask = input.nextDouble();
        
        final double WW_WEIGHT = 0.20;
        final double PT_WEIGHT = 0.50;
        final double EXAM_WEIGHT = 0.30;
        final double PASSING = 75.0;
        final double EXAM_TOTAL = 100.0;
        
        
        double gradeBeforeExam = writtenwork * WW_WEIGHT + performancetask * PT_WEIGHT;
        double examNeeded = (PASSING - gradeBeforeExam)/ EXAM_WEIGHT;
        double highestPossible = gradeBeforeExam + EXAM_TOTAL * EXAM_WEIGHT; 
        
        System.out.println();
        System.out.printf("Name: %s%n", name);
        System.out.printf("Written Work: %.2f%n", writtenwork);
        System.out.printf("Performance Task: %.2f%n", performancetask);
        System.out.printf("Grade Before Exam: %.2f%n", gradeBeforeExam);
        System.out.printf("Exam Score Needed: %.2f%n", examNeeded);
        System.out.printf("Highest Possible Grade: %.2f%n", highestPossible);
        
    }
}
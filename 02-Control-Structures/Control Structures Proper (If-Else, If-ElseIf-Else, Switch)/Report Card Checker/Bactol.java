import java.util.Scanner;

public class Bactol{
    public static void main(String[] args){
    Scanner input = new Scanner(System.in);
    
        System.out.print("Enter your name: ");
        String name = input.nextLine();
    
        System.out.print("Enter first quarter grade: ");
        int q1 = input.nextInt();
        System.out.print("Enter second quarter grade: ");
        int q2 = input.nextInt();
        System.out.print("Enter third quarter grade: ");
        int q3 = input.nextInt();
        System.out.print("Enter fourth quarter grade: ");
        int q4 = input.nextInt();
    
        double average = (q1 + q2 + q3 + q4) / 4.0;
    
        System.out.println("Name: " + name);
        System.out.printf("Average: %.2f%n", average);
    
        System.out.print("Descriptor: ");

        if (average >= 90) {
            System.out.println("Outstanding");
        } else if (average >= 85) {
            System.out.println("Very Satisfactory");
        } else if (average >= 80) {
            System.out.println("Satisfactory");
        } else if (average >= 75) {
            System.out.println("Fairly Satisfactory");
        } else {
            System.out.println("Did Not Meet Expectations");
        }
        
        System.out.print("Remarks: ");
        
        if (average >= 75) {
            System.out.println("Passed");
        } else {
            System.out.println("Failed");
        }
        
        System.out.print("Honor: ");
    
        if (average >= 98) {
            System.out.println("With Highest Honors");
        } else if (average >= 95) {
            System.out.println("With High Honors");
        } else if (average >= 90) {
            System.out.println("With Honors");
        } else {
            System.out.println("None");
        }
    }
}
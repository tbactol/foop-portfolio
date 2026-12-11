import java.util.Scanner;

public class Bactol{
    public static void main(String[] args){
        final int SchoolDays = 5;
        Scanner input = new Scanner(System.in);
        String name = input.nextLine(); 
        double weekly = input.nextDouble();
        double daily = weekly / SchoolDays;
        System.out.println("Name: " + name);
        System.out.printf("Weekly Allowance: P%.2f%n", weekly);
        System.out.printf("Daily Allowance: P%.2f%n", daily);
    }
}
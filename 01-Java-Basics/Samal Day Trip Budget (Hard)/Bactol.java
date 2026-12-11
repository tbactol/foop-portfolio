import java.util.Scanner;

public class Bactol{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        final double boatFare = 30.00;
        final double beachEntranceFee = 150.00;
        final double cottage = 1500.00;
        
        String Leader = input.nextLine();
        int GroupSize = input.nextInt();
        int totalTimeTraveledinMinutes = input.nextInt();
        int Budget = input.nextInt();
        
        double totalBoatFare = boatFare * 2 * GroupSize;
        double totalEntranceFee = beachEntranceFee * GroupSize;
        double totalCost = totalBoatFare + totalEntranceFee + cottage;
        double costPerPerson = totalCost / GroupSize;
        int hours = totalTimeTraveledinMinutes / 60;
        int minutes = totalTimeTraveledinMinutes % 60;
        boolean withinBudget = costPerPerson <= Budget;
        
        
        System.out.println("Day Trip to \"Island Garden City of Samal\"");
        System.out.println("Leader: " + Leader);
        System.out.println("Group Size: " + GroupSize);
        System.out.printf("%-14s%12s%n", "Item", "Amount (P)");
        System.out.printf("%-14s%12.2f%n", "Boat Fare", totalBoatFare);
        System.out.printf("%-14s%12.2f%n", "Entrance Fee", totalEntranceFee);
        System.out.printf("%-14s%12.2f%n", "Cottage", cottage);
        System.out.printf("%-14s%12.2f%n", "Total", totalCost);
        System.out.printf("%-14s%12.2f%n", "Per Person", costPerPerson);
        System.out.println("Travel Time: " + hours + " hr " + minutes + " min");
        System.out.println("Within Budget: " + withinBudget);
        }
}
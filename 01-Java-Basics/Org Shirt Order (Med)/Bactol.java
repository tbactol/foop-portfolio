import java.util.Scanner;

public class Bactol{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        final double price = 285.00;
        final int packsize = 5;
    
        int Shirts = input.nextInt();
        input.nextLine();
        String Buyer = input.nextLine();
        char Size = input.nextLine().charAt(0);
        double AmountPaid = input.nextDouble();
        
        int Packs = Shirts / packsize;
        int LooseShirts = Shirts % packsize;
        
        double TotalCost = price * Shirts;
        double Balance = TotalCost - AmountPaid;
        int PercentPaid = (int) (AmountPaid / TotalCost * 100);
        boolean FullyPaid = AmountPaid >= TotalCost;
        
        
        
        System.out.printf("Buyer: %s%n", Buyer);
        System.out.printf("Size: %c%n", Size);
        System.out.printf("Shirts: %d%n", Shirts);
        System.out.printf("Packs of 5: %d%n", Packs);
        System.out.printf("Loose Shirts: %d%n" , LooseShirts);
        System.out.printf("Total Cost: P%.2f%n", TotalCost);
        System.out.printf("Amount Paid: P%.2f%n", AmountPaid);
        System.out.printf("Balance: P%.2f%n", Balance);
        System.out.printf("Percent Paid: %d%%%n", PercentPaid);
        System.out.printf("Fully Paid: %b%n", FullyPaid);
    }
}
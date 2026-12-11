import java.util.Scanner;

public class Bactol{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        String name = input.nextLine();
        char type = input.next().charAt(0);
        int overdue = input.nextInt();
        
        double ratePerDay;
        if (type == 'R'){
            ratePerDay = 20.00;
        }
        else if (type == 'F'){
            ratePerDay = 10.00;
        }
        else {
            ratePerDay = 5.00;
        }
        
        double fine = overdue * ratePerDay;
        
        String status;
        if (fine >= 100){
            status = "Suspended";
        } else {
            status = "Allowed";
        }
        
        System.out.println("Borrower: " + name);
        System.out.println("Days Overdue: " + overdue);
        System.out.printf("Fine: P%.2f%n", fine);
        System.out.printf("Borrowing: " + status);

        
    }
}
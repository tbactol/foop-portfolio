import java.util.Scanner;

public class Bactol{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        int[] grades = new int[5];

        System.out.print("How many grades will you input?");
        int numGrades = input.nextInt();

        int passCount = 0;
        int failCount = 0;
        
        for(int i = 1; i <= numGrades; i++){
            System.out.print("Enter Grade " + i + ": ");
            double grade = input.nextDouble();
            
            if (grade >= 75){
                passCount++;
            } else {
                failCount++;
            }
            
        }
        
        System.out.println("\nResults");
        System.out.println("Pass: " + passCount);
        System.out.println("Fail: " + failCount);
        
        input.close();
    }
}

import java.util.Scanner;

public class Bactol{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        String exercise = input.nextLine();
        int sets = input.nextInt();
        int reps = input.nextInt();
        
        System.out.println("Exercise: " + exercise);
        
        for (int set = 1; set <= sets; set++){
            System.out.print("Set " + set + ":");
            
            for (int rep = 1; rep <= reps; rep++){
                System.out.print(" " + rep);
            }
            System.out.println();
        }
        
        System.out.println("Total Reps: " + (sets * reps));
    }
}
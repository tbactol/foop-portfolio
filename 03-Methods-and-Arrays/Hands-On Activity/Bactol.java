import java.util.Scanner;

public class Bactol{
    public static void main(String[] args){
    Scanner input = new Scanner(System.in);
    int[] favoriteNumber = new int[5];
    
    for (int i = 0; i < favoriteNumber.length; i++){
        favoriteNumber[i] = input.nextInt();
       
    }
    
    System.out.println("Your favorite numbers are:");
    for (int i = 0; i < favoriteNumber.length; i++){
        System.out.println("Number " + (i + 1) + ": " + favoriteNumber[i]);
        
    }
    
    input.close();
    
    }
}

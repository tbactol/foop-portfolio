import java.util.Scanner;

public class Bactol{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        int firstFloor = input.nextInt();
        int lastFloor = input.nextInt();
        int unitsPerFloor = input.nextInt();
        
        int totalUnits = 0;
        
        for (int floor = firstFloor; floor <= lastFloor; floor++){
            if (floor == 13){
                continue;
            }
            System.out.print("Floor " + floor + ":");
            
            for (int unit = 1; unit <= unitsPerFloor; unit++){
                System.out.printf("%5d", (floor * 100 + unit));
                totalUnits++;
            }
            System.out.println();
        }
        System.out.println("Total Units: " + totalUnits);
    }
}
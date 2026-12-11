import java.util.Scanner;

public class Bactol{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        final double LOWEST_NORMAL = 18.5;
        final double OVERWEIGHT = 25.0;
        
        String name = scanner.nextLine();
        double weight = scanner.nextDouble();
        double height = scanner.nextDouble();
        
        double meterHeight = height / 100;
        double BMI = weight / (meterHeight * meterHeight);
        boolean normal = (BMI >= LOWEST_NORMAL) && (BMI < OVERWEIGHT);
        
        System.out.printf("Name: %s%n", name);
        System.out.printf("Weight: %.2f kg%n", weight);
        System.out.printf("Height: %.2f m%n", meterHeight);
        System.out.printf("BMI: %.2f%n", BMI);
        System.out.printf("Normal BMI: %b%n", normal);
        
        scanner.close();
    }
    
}
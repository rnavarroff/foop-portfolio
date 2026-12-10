import java.util.Scanner;

public class Navarro{
    public static void main (String [] args){
        Scanner input = new Scanner(System.in);
        
        String name = input.nextLine();
        double weight = input.nextDouble();
        double height = input.nextDouble() / 100;
        
        double LOWEST_NORMAL = 18.5;
        double OVERWEIGHT = 25.0;
        
        double bmi = weight / (height * height);
        boolean normal = bmi >=LOWEST_NORMAL && bmi<OVERWEIGHT;
        
        System.out.printf("Name: %s%n", name);
        System.out.printf("Weight: %.2f kg%n",  weight);
        System.out.printf("Height: %.2f m%n", height);
        System.out.printf("BMI: %.2f%n", bmi);
        System.out.printf("Normal BMI: %b%n", normal);
    }
}
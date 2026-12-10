import java.util.Scanner;

public class Navarro {
    public static void main(String [] args){
        Scanner input = new Scanner(System.in);
        
        double priceMeal = input.nextDouble();
        int quantity = input.nextInt();
        double cashGiven = input.nextDouble();
        
        double total = priceMeal * quantity;
        double change = cashGiven - total;
        
        System.out.printf("Total: P%.2f%n", total);
        System.out.printf("Cash: P%.2f%n", cashGiven);
        System.out.printf("Change: P%.2f%n", change);
        
    }
}
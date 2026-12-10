import java.util.Scanner;

public class Navarro {
    public static void main (String [] args){
        Scanner input = new Scanner (System.in);
        String item = input.nextLine();
        double price = input.nextDouble();
        double amountSaved = input.nextDouble();
        
        
        double totalSavings = 0.0;
        int weeksNeeded = 0; 
    
        for ( int week = 1; totalSavings < price; week++){
            totalSavings += amountSaved;
            System.out.printf("Week %d: P%.2f%n", week, totalSavings);
            weeksNeeded = week;
        }
        
        double extraMoney = totalSavings - price;
        
        System.out.println("Item: " + item);
        System.out.println("Weeks Needed: "+ weeksNeeded);
        System.out.printf("Extra Money: P%.2f%n", extraMoney);
        input.close();
    }
}
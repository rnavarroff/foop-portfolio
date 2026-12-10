import java.util.Scanner;

public class Navarro{
    public static void main (String [] args){
        Scanner input = new Scanner (System.in);
        
        double balance = input.nextDouble();
        int choice = input.nextInt();
        
        while (choice != 4){
            switch (choice) {
                case 1:
                    double cashIn = input.nextDouble();
                    balance += cashIn;
                    System.out.printf("Cash In: P%.2f | Balance: P%.2f%n", cashIn, balance);
                    break;
                case 2:
                    double payment = input.nextDouble();
                    if (payment <= balance){
                        balance -= payment;
                        System.out.printf("Payment: P%.2f | Balance: P%.2f%n", payment, balance);
                    } else {
                        System.out.println("Payment declined. Not enough balance.");
                    }
                    break;
                case 3: 
                    System.out.printf("Balance: P%.2f%n", balance);
                    break;
                default:
                    System.out.println("Invalid choice.");
                    
                    
            }
            choice = input.nextInt();   
            
            
        }
        System.out.println("Thank you!");
        System.out.printf("Final Balance: P%.2f%n", balance);
    }   
    
}
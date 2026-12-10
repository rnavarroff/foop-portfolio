import java.util.Scanner;

public class Navarro {
    public static void main (String [] args){
        Scanner input = new Scanner(System.in);
        
        String name = input.nextLine();
        char bookType = input.next().charAt(0);
        int numberOfDays = input.nextInt();
        
        double ratePerDay;
        if (bookType == 'R') {
            ratePerDay = 20.00;
        } else if (bookType == 'F') {
            ratePerDay = 10.00;
        } else {
            ratePerDay = 5.00;
        }
        
        double fine = ratePerDay * numberOfDays;
        
        String borrowFine;
        if (fine >= 100) {
            borrowFine = "Suspended";
        } else {
            borrowFine = "Allowed";
        }
        
        
        
        
        System.out.printf("Borrower: %s%n", name);
        System.out.printf("Days Overdue: %d%n", numberOfDays);
        System.out.printf("Fine: P%.2f%n", fine);
        System.out.printf("Borrowing: %s%n", borrowFine);
        
    }
}
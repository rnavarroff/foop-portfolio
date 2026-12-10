import java.util.Scanner;

public class Navarro{
    public static void main(String [] args){
        Scanner input = new Scanner(System.in);
        final double shirtCost = 285.00;
        final int packs = 5;
        
        int shirt = input.nextInt();
        input.nextLine();
        String name = input.nextLine();
        char size = input.next().charAt(0);
        double amountPaid = input.nextDouble();
        
        int pack5 = shirt / packs;
        int looseShirt = shirt % packs;
        double totalCost = shirt * shirtCost;
        double balance = totalCost - amountPaid;
        int percentPaid = (int)((amountPaid / totalCost) * 100);
        boolean fullyPaid = amountPaid >= totalCost;
        
        
        System.out.printf("Buyer: %s%n", name);
        System.out.printf("Size: %c%n", size);
        System.out.printf("Shirts: %d%n", shirt);
        System.out.printf("Packs of 5: %d%n", pack5);
        System.out.printf("Loose Shirts: %d%n", looseShirt);
        System.out.printf("Total Cost: P%.2f%n", totalCost);
        System.out.printf("Amount Paid: P%.2f%n", amountPaid);
        System.out.printf("Balance: P%.2f%n", balance);
        System.out.printf("Percent Paid: %d%%%n", percentPaid);
        System.out.printf("Fully Paid: %b%n", fullyPaid);
        
    }
}
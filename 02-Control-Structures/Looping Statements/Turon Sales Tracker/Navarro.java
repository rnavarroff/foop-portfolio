import java.util.Scanner;

public class Navarro {
    public static void main (String [] args){
        Scanner input = new Scanner (System.in);
        final double TURON_RATE = 15.00;
        final int SOLD_OUT = 120;
        int schoolDays = input.nextInt();
        
        int totalPieces = 0;
        int soldOutDays = 0;
        
        for (int day = 1; day <= schoolDays; day++){
            int pieces = input.nextInt();
            System.out.println("Day " +day+ ": " +pieces+ " pieces");
            totalPieces += pieces;
            if (pieces >= SOLD_OUT){
                soldOutDays++;
            }
        }
        
        double sales = totalPieces * TURON_RATE;
        double average = (double) totalPieces / schoolDays;
        
        System.out.println("Total Pieces: " + totalPieces);
        System.out.printf("Total Sales: P%.2f%n", sales);
        System.out.printf("Average per Day: %.2f%n", average);
        System.out.println("Sold-Out Days: " + soldOutDays);
        
    }
}
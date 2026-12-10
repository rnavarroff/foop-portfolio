import java.util.Scanner;

public class Navarro{
    public static void main (String [] args){
        Scanner input = new Scanner (System.in);
        
        int numberRows = input.nextInt();
        int seatPerRow = input.nextInt();
        
        int seat = 1;
        for(int row = 1; row <= numberRows; row++){
            System.out.print("Row " + row + ":");
            for (int col = 1; col <= seatPerRow; col++){
                System.out.printf("%4d", seat );
                seat++;
            }
            System.out.println();
            
        }
        System.out.println("Total Seats: " + (seat - 1) );
        input.close();
    
        
    }
}
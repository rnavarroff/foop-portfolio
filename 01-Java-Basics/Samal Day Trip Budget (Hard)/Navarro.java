import java.util.Scanner;

public class Navarro {
    public static void main(String [] args){
        Scanner input = new Scanner(System.in);
        
        String name = input.nextLine();
        int groupSize = input.nextInt();
        int travelTime = input.nextInt();
        int budgetP = input.nextInt();
        
        int travelHr = travelTime / 60;
        int travelM = travelTime % 60;
        double boatFare = (2*30.00)*groupSize;
        double beachEntrance = 150.00f*groupSize;
        final double cottageFee = 1500.00;
        
        double total = (boatFare + beachEntrance + cottageFee);
        double perPerson = total / groupSize;
        boolean withinBudget = perPerson <= budgetP;
        

        
        System.out.printf("Day Trip to \"Island Garden City of Samal\"%n");
        System.out.printf("Leader: %s%n", name);
        System.out.printf("Group Size: %d%n", groupSize);
        System.out.printf("%-14s%12s%n", "Item", "Amount (P)");
        System.out.printf("%-14s%12.2f%n", "Boat Fare", boatFare);
        System.out.printf("%-14s%12.2f%n", "Entrance Fee", beachEntrance);
        System.out.printf("%-14s%12.2f%n", "Cottage", cottageFee);
        System.out.printf("%-14s%12.2f%n", "Total", total);
        System.out.printf("%-14s%12.2f%n", "Per Person", perPerson);
        System.out.printf("Travel Time: %d hr %d min%n", travelHr, travelM);
        System.out.printf("Within Budget: %b", withinBudget);
        
      
    
    }
}
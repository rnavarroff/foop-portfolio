import java.util.Scanner;

public class Navarro{
    public static void main (String [] args){
        Scanner input = new Scanner(System.in);
        
        String name = input.nextLine();
        int quarter1 = input.nextInt();
        int quarter2 = input.nextInt();
        int quarter3 = input.nextInt();
        int quarter4 = input.nextInt();
        
        int totalGrade = quarter1 + quarter2 + quarter3 + quarter4;
        double average = totalGrade / 4.0;
        
        String descriptor;
        if (average >= 90) {
            descriptor = "Outstanding";
        } else if (average >= 85 ) {
            descriptor = "Very Satisfactory";
        } else if (average >= 80 ) {
            descriptor = "Satisfactory";
        } else if (average >= 75 ) {
            descriptor = "Fairly Satisfactory";
        } else {
            descriptor = "Did Not Meet Expectations";
        }
            
        
        String remarks;
        if (average >= 75) {
            remarks = "Passed";
        } else {
            remarks = "Failed";
        }
        
        String honor;
        if (average >= 98) {
            honor = "With Highest Honors";
        } else if (average >= 95) {
            honor = "With High Honors";
        } else if (average >= 90) {
            honor = "With Honors";
        } else {
            honor = "None";
        }
            
            
        
        System.out.printf("Name: %s%n", name);
        System.out.printf("Average: %.2f%n", average);
        System.out.printf("Descriptor: %s%n", descriptor);
        System.out.printf("Remarks: %s%n", remarks);
        System.out.printf("Honor: %s%n", honor);
        
        
        
    }
}
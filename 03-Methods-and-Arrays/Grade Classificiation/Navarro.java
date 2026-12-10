import java.util.Scanner;

public class Navarro{
    public static void main (String [] args){
        Scanner input = new Scanner (System.in);
        
        
        int pass = 0;
        int fail = 0;
        
        System.out.println("How many grades will you input? ");
        int number = input.nextInt();
        
        int grade[] = new int[number];
        
        
        for(int i = 0; i < number; i++){
            System.out.printf("Enter grade " + (i + 1) + ": ");
            grade[i] = input.nextInt();
            
            if (grade[i] >= 75){
                pass++;
            }else {
                fail++;
            }
        }
        
        
        
        System.out.println("Results: ");
        System.out.println("Pass: " + pass);
        System.out.println("Fail: " + fail);
    }
}
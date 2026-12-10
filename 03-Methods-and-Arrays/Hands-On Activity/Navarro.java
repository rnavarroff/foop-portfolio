import java.util.Scanner;

public class Navarro{
    public static void main (String [] args){
        Scanner input = new Scanner (System.in);
        
        int numbers[] = new int[5];
        
        
        for (int i = 0; i < 5; i++){
            numbers[i] = input.nextInt();

        }
        
        System.out.println("Your favorite numbers are: ");
        for (int j = 0; j < 5; j++){
            System.out.print("Number " + (j + 1) + ": ");
            System.out.println(numbers[j]);
        }
        
    }
}
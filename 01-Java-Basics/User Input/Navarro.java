import java.util.Scanner;

public class Navarro{
    public static void main (String [] args) {
        Scanner input = new Scanner(System.in);
        
        String name = input.nextLine();
        double writtenWork = input.nextDouble();
        double performanceTask = input.nextDouble();
        
        System.out.printf("Name: %s%n", name);
        System.out.printf("Written Work: %.2f%n", writtenWork);
        System.out.printf("Performance Task: %.2f%n", performanceTask);
        
        double gradeBexam = (writtenWork * 0.20) + (performanceTask * 0.50);
        double examSn = (75 - gradeBexam) / 0.30;
        
        System.out.printf("Grade Before Exam: %.2f%n", gradeBexam);
        System.out.printf("Exam Score Needed: %.2f%n", examSn);
        System.out.printf("Highest Possible Grade: %.2f%n", (100 * 0.30) + gradeBexam);
        
        
        
        
    }
}
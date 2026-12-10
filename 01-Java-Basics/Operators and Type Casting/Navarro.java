public class Navarro{
    public static void main(String [] args) {
        
        int seconds = 4000;
        int quiz1 = 85;
        int quiz2 = 90;
        int quiz3 = 78;
        
        int hours = seconds / 3600;
        int minutes = (seconds % 3600) / 60;
        int remainingSeconds = seconds % 60;
        
        double average = (double) (quiz1 + quiz2 + quiz3) / 3;
        
        boolean isEven = seconds % 2 == 0;
        
        
        System.out.println(seconds + " seconds = " + hours + " hr " + minutes + " min " + remainingSeconds + " sec");
        System.out.println("Average of " + quiz1 + ", " + quiz2 + ", " + quiz3 + ", " + " = " + average);
        System.out.println("Is " + seconds + " even? " + "true");
    }
}
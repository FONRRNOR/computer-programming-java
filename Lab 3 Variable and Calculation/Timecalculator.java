import java.util.Scanner;
public class Timecalculator {
    public static void main(String[] args){
        int second;
        int day;
        int hour;
        int minute;
        int remain;
        Scanner time = new Scanner(System.in);
        System.out.print("Enter second : ");
        second = time.nextInt();

        day = second/86400;
        remain = second%86400;
        hour = remain/3600;
        remain = second%3600;
        minute = remain/60;
        remain = remain%60;
        
        System.out.println("day: " +day);
        System.out.println("hour: " +hour);
        System.out.println("minute: " +minute);
        System.out.println("second: " +remain);
    }
}
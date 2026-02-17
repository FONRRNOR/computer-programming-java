import java.util.Scanner;
    public class HoursWork {
        public static void main (String [] args) {

            Scanner input = new Scanner(System.in);
            
            int hour;
            double priceless;
            double priceover;

            System.out.print("Enter the hour work : ");
            hour = input.nextInt();

            priceless = hour*8;
            priceover = 320.0 + (12*(hour-40));

            if (hour<=40) 
            System.out.println("Your price : $" + priceless); 

            else
            System.out.println("Your price : $" + priceover); 
        }
    }
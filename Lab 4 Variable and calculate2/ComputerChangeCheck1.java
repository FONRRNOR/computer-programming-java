import java.util.*;

    public class ComputerChangeCheck1 {
        public static void main(String[] args) {
            // Create a Scanner
        Scanner input= new Scanner(System.in);

            // Receive the amount
        System.out.print("Enter an amount, example 1156 : ");
        double amount = input.nextDouble();

        int remainingAmount = (int) (amount * 1);

            // Find the number of onr dollars
        int numberOfOneDollars = remainingAmount / 100;
        remainingAmount = remainingAmount % 100;

            // Find the number of quarters in the renmaining amount
        int numberOfQuarters = remainingAmount / 25;
        remainingAmount = remainingAmount % 25;

            // Find the number of dimes in the remaining amount
        int numberOfDimes = remainingAmount / 10;
        remainingAmount = remainingAmount % 10;

            // Find the number of nickles in the remaining amount
        int numberOfNickles = remainingAmount / 5;
        remainingAmount = remainingAmount % 5;

            // Find the number of pennies in the remaining amount
        int numberOfPennies = remainingAmount ;

            // Find the cents
        int numberOfCents =(numberOfQuarters*25)+(numberOfDimes*10)+(numberOfNickles*5)+(numberOfPennies*1);
            // Display results
        System.out.println("your amount : " + amount + " consists of");
        System.out.println("   " + numberOfOneDollars + " dollars");
        System.out.println("   " + numberOfCents + " cents");
        
        }
    }
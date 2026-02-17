import java.util.*;

    public class ComputerChangeTutorial {
        public static void main(String[] args) {
            // Create a Scanner
        Scanner input= new Scanner(System.in);

            // Receive the amount
        System.out.print("Enter an amount in double, for example, 11.56 : ");
        double amount = input.nextDouble();

        int remainingAmount = (int) (amount * 100);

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

            // Display results
        System.out.println("your amount : " + amount + " consists of");
        System.out.println("   " + numberOfOneDollars + " dollars");
        System.out.println("   " + numberOfQuarters + " quarters");
        System.out.println("   " + numberOfDimes + " dimes");
        System.out.println("   " + numberOfNickles + " nickles");
        System.out.println("   " + numberOfPennies + " pennies");
        }
    }
    
import java.util.Scanner;

public class amount {

    public static void main(String [] args) {
        
        Scanner input = new Scanner(System.in);
        double inveatmentamount;
        double annualinterestrate;
        double numberofyear;
        double investmentvalue;

        System.out.print("pls enter inveatment amount : ");
        inveatmentamount = input.nextDouble();

        System.out.print("pls enter annual interest rate : ");
        annualinterestrate = input.nextDouble();

        System.out.print("pls enter number of year : ");
        numberofyear = input.nextDouble();

        annualinterestrate = annualinterestrate / 100;
        investmentvalue = inveatmentamount * Math.pow((1 + annualinterestrate), numberofyear);

        System.out.println("amount is : " + inveatmentamount);
        System.out.println("annual interest rate : " + annualinterestrate);
        System.out.println("number of year : " + numberofyear);
        System.out.println("the future investment value is : " + investmentvalue);

    }
}

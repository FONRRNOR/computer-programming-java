import java.Scanner.*;
import java.util.Scanner;
    public class Payroll {
        public static void main(String[] args) {
            Scanner input = new Scanner(System.in);
        
            // receive the input
        System.out.print("Enter the Employee's name : ");
        String name = input.next();
        System.out.print("Enter the Hours work : ");
        double hrwork = input.nextDouble();

            // the process calculate and declare variable
        double PAYRATE = 6.75;
        double grosspay = hrwork * PAYRATE;
        double Federal = grosspay * 0.2;
        double State = grosspay * 0.09;
        double Total = Federal + State;
        double Netpay = grosspay - Total;

        System.out.println("Employee's name : "+name);
        System.out.println("Hours work " +hrwork+" hour");
        System.out.println("Pay rate: $6.75");
        System.out.println("Gross pay: $" +grosspay);
        System.out.println("Deductions:");
        System.out.println("      Federal withholding (20.0%):$" +Federal);
        System.out.println("      State withholding (9.0%):$" +State);
        System.out.println("      Total Deduction:$"+Total);
        System.out.println("Net pay:$"+Netpay);

        }
    }
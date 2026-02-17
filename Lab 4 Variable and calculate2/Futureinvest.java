import java.util.Scanner;
    public class Futureinvest {
        public static void main(String[] args) {
            Scanner input = new Scanner(System.in);
            System.out.print("amount : ");
            double investment = input.nextDouble();

            System.out.print("interest rate: ");
            double i = input.nextDouble();

            System.out.print("number of year: ");
            double year = input.nextDouble();

            double r = i / 100 ;

            double Futureinvest = investment * Math.pow(1 + r , year) ;
            System.out.println(Futureinvest) ; 
        }
    }
import java.util.Scanner;

public class TemperatureMax {
    public static void main(String [] args) {

        Scanner input = new Scanner(System.in);
        while (1==1) {

            System.out.print("Temperature Converter : ");
            double temperature = input.nextDouble();

            System.out.println("Choose the formular : ");
            System.out.println("f. celsius to Fahrenheit");
            System.out.println("c. Fahrenheit to Celsius");

            System.out.print("Enter your choice (f or c) and b ( b is exit the program) : ");
            String choice = input.next();
            if (choice.equals("b")) {
                break;
            }
            
            double a = max(choice, temperature);
            System.out.println(" " +a);            
        }
    }
    public static double max(String c, double num){
        
        double a = 0;
        if (c.equals("f")) 
            a = (num *9/5)+32;
        else if (c.equals("c")) 
            a = (num-32) * 5/9;
        return a;
    }


}


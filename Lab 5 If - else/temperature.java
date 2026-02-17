import java.util.Scanner;
    public class temperature {
        public static void main(String [] args) {
            
            Scanner Temperature = new Scanner(System.in);
            
            System.out.print("Temperature Converter : ");
            double temperature = Temperature.nextDouble();

            System.out.print("Choose the formular : ");
            System.out.println("F. celsius to Fahrenheit");
            System.out.println("C. Fahrenheit to Celsius");

            System.out.print("Enter your choice (F or C) : ");
            String choice = Temperature.next();

            double temp;
            if (choice.equals("F")) {
                temp = (temperature *9/5)+32;
                System.out.print("Temp.: " + temp +"F");
            }
            else if (choice.equals("C")){
                temp = (temperature-32) * 5/9;
                System.out.print("Temp.: " + temp +"C");
            }
            else {
                System.out.print("Invaild choice. Please enter F or C.");
            }
        }
    }

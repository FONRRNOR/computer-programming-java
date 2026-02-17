import java.util.Scanner;
    public class compare {
        public static void main(String [] args){

            Scanner input = new Scanner(System.in);
            
            int first;
            int second;

            System.out.print("Enter the first number : ");
            first = input.nextInt();

            System.out.print("Enter the second number : ");
            second = input.nextInt();

            if (first > second)
            System.out.println("The fisrt number is greater than second");

            else if (second > first)
            System.out.println("The fisrt number is no greater than the second");

            else
            System.out.println("These two number are equal");
        
        }
    }
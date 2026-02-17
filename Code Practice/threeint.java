import java.util.Scanner;
public class threeint {
    public static void main(String [] args) {
        Scanner input = new Scanner(System.in);
         
         int num1;
         int num2;
         int num3;

         System.out.print("Enter the first number :");
        num1 = input.nextInt();
         System.out.print("Enter the second number :");
        num2 = input.nextInt();
         System.out.print("Enter the third number : ");
        num3 = input.nextInt();

        if (num1 <= num2 && num1 <= num3) {
            System.out.print(num1 );
            if (num2 <=num3) {
                System.out.print(num2 );
                System.out.print(num3 );
            }
            else {
                System.out.print(num3 );
                System.out.print(num2 );
            }
        }
        if (num2 <= num1 && num2 <= num3 ) {
            System.out.print(num2);
            if (num1 <=num3 ) {
                System.out.print(num1 );
                System.out.print(num3 );
            }
            else {
                System.out.print(num3 );
                System.out.print(num1 );
            }
        }
        if (num3 <= num2 && num3 <= num1) {
            System.out.print(num3 );
            if (num1 <=num2) {
                System.out.print(num1 );
                System.out.print(num2 );
            }
            else {
                System.out.print(num2 );
                System.out.print(num1 );
            }
        }
        }
     
        }


    

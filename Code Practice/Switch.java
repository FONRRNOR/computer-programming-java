import java.util.Scanner;
    public class Switch {
        public static void main (String [] arg){
            Scanner input = new Scanner(System.in);

            System.out.print("Enter the degree : ");
            double degree = input.nextDouble();
            degree = Math.toRadians(degree);
            
            System.out.print("Select function \n1. sin \n2. cos \n3. tan \n4. sinh \n5. cosh \n6. tanh \n :");
            int function = input.nextInt();
            switch (function) {
                case 1: 
                System.out.print("sin : " +Math.sin(degree));
                break;
                case 2:
                System.out.print("cos : " +Math.cos(degree));
                break;
                case 3:
                System.out.print("tan : " +Math.tan(degree));
                break;
                case 4:
                System.out.print("sinh : " +Math.sinh(degree));
                break;
                case 5:
                System.out.print("cosh : " +Math.cosh(degree));
                break;
                case 6:
                System.out.print("tanh : " +Math.tanh(degree));
                break;
                case 7:
                System.out.print("Error");
                break;
            }
            
        }
    }
import java.util.Scanner ;
public class numless {
    public static void main(String [] args) {

    Scanner input = new Scanner(System.in);
    int num1 ;
    int num2 ;
    int num3 ;
    int temp ;

    System.out.print("Enter the first number : ");
        num1 = input.nextInt();
    System.out.print("Enter the second number : ");
        num2 = input.nextInt();
    System.out.print("Enter the tirnd number : ");
        num3 = input.nextInt();

    if (num1 > num2){
        temp = num1;
        num1 = num2;
        num2 = temp;
    }
    if (num2 > num3){
    temp = num2;
    num2 = num3;
    num3 = temp;
        if (num1 > num2) {
            temp = num1;
            num1 = num2;
            num2 = temp;
            }
        }
        System.out.print(num1);
        System.out.print(num2);
        System.out.print(num3);
    }
}
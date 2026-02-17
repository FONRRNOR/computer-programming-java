import java.util.Scanner;

public class DistanceMax {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        
        System.out.print("Input X1 : ");
        double x1 = input.nextInt();
        System.out.print("Input y1 : ");
        double y1 = input.nextInt();
        System.out.print("Input X2 : ");
        double x2 = input.nextInt();
        System.out.print("Input y2 : ");
        double y2 = input.nextInt();
        double k = distance(x1, y1, x2, y2);
        
        System.out.println(" The points : (" + x1 +
        " , " + y1 + " )( " + x2 + " , " + y2 + " ) is : " + k);
    }

    public static double distance(double num1, double num2, double num3, double num4){
        double k;
    k = Math.pow(Math.pow((num1-num3),2.0)+Math.pow((num4-num2),2.0),0.5);
    return k;
    }
}
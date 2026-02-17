import java.util.Scanner;
public class cylinder {
    public static void main(String [] args) {
        double radius;
        double area;
        double PI=3.1428;
        double length;
        double volume;
    Scanner input = new Scanner(System.in);
    System.out.print("Enter radius : ");
    radius = input.nextDouble();
    PI = 3.1428;
    area = radius*radius*PI;
    System.out.println("The area of cylinder = " +area);
    System.out.print("Enter length : ");
    length = input.nextDouble();
    volume = area*length;
    System.out.println("The volume is = " +volume);
    }
}
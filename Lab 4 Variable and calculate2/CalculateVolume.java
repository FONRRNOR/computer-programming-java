import java.util.Scanner;

public class CalculateVolume {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("number of radius: ");
        double radius = input.nextDouble();
        double pi = 3.1416;
        double volume = (1.33333333 * pi * radius * radius * radius );
        double surface = (4 * pi * radius * radius );

        System.out.println("value of volume: "+volume);
        System.out.println("area of surface: "+surface);
    }
    
}
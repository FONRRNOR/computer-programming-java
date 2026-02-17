import java.util.Scanner ;
public class quadrant {
    public static void main(String [] args) {

    Scanner input = new Scanner(System.in);

    System.out.print("Enter the angle : ");
    int angle = input.nextInt();

    if (angle >0 && angle <90) {
    System.out.println("angle in the Quadrant 1");
    }
    else if (angle >90 && angle <180) {
    System.out.println("angle in the Quadrant 2");
    }
    else if (angle >180 && angle <270) {
    System.out.println("angle in the Quadrant 3");
    }
    else if (angle >270 && angle <360) {
    System.out.println("angle in the Quadrant 4");
    }
    else if (angle % 90 ==0 ){
    System.out.println("an axis");
    }
    }
}
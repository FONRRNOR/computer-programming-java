import java.util.Scanner;
public class Convert {
    public static void main(String[] args) {
        int dollar;
        double exchange = 31.8245;
        double bath;
        Scanner input = new Scanner(System.in);
        System.out.print("US dollar: ");
        dollar = input.nextInt();
        System.out.println("exchange = 31.8245:");
        exchange = 31.8245;
        bath = dollar*31.8245;
        System.out.println("Bath is "+bath);
    }
}

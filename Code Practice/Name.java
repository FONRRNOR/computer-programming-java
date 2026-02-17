import java.util.Scanner;
public class Name {
    public static void main(String [] args) {
        //Declare and assign veriable in string type
        String name;
        String nickname = "Fornor";

        //Read the String by Scanner
        Scanner input = new Scanner(System.in);
        System.out.print("Enter your name: ");
        name = input.next();

        //Print the data in String
        System.out.println("Your name is "+name);
        System.out.println("Your nick name is "+nickname);
    }
}
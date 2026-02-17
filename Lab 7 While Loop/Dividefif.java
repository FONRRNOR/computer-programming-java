import java.util.Scanner;
public class Dividefif {
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        int i = 1;
        System.out.print("Enter the number : ");
        int number = input.nextInt();
        int count = 0;

        while (i < number){
            
                if (i %5 ==0 ^ i%7 ==0) {
                   System.out.print(" "+i);
                   count++;

                if(count == 10){
                    System.out.println("");
                
                }

                }
                i++;
            }
        }
    }

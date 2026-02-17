import java.util.Scanner;

public class Factorial {
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the number : ");
        int num = input.nextInt();
        int Ans = 1;

        System.out.print(num+"!"+" = ");

        for (int j=num; j >=1 ;j--){
            System.out.print(j+" * ");
        }

        for (int i=num; i >=1 ;i--)
            Ans *= i;
        System.out.print("= "+Ans);
    }
}

        
        
         

        

    

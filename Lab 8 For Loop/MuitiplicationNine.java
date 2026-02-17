
public class MuitiplicationNine {
    public static void main(String[] args) {
        System.out.println("     Multiplication Table");

        System.out.print("    ");
        for (int j=9;j>0;j--){
        System.out.print("   " +j);
        }

        System.out.println("\n-------------------------------------------");
        
        for (int i=9;i>0;i--){
            System.out.print(i+" | ");
                for (int j=9 ; j >0 ; j--){
                System.out.printf("%4d",j*i);
        }
        System.out.println();
    }
} 

}
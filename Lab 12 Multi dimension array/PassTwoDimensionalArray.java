import java.util.Scanner;

public class PassTwoDimensionalArray {
    public static void main(String[] args) {
        int[][] m = getArray();
        System.out.println("\nSum of all elements is " + sum(m));
        display(m);
    }
    public static int[][] getArray() {
        Scanner input = new Scanner(System.in);

        int[][] m = new int [2][3];
        System.out.println("Enter " + m.length + " rows and " + m[0].length + " columns: ");
        for (int i = 0; i < m.length; i++)
            for (int j = 0; j < m[i].length; j++)
                m[i][j] = input.nextInt();

        return m;
    }
    
    public static int sum(int[][]m) {
        int total = 0;
        for (int row = 0; row < m.length; row++) {
            for (int columns = 0; columns < m[row].length; columns++) {
                total += m[row][columns];
            }
        }
        return total;
    }

    public static void display(int[][]m) {
        for(int row = 0; row < m.length; row++ ){
            for (int columns = 0; columns < m[row].length ; columns++){
                System.out.print(m[row][columns] + " ");
            }
            System.out.println();
        }
    }
}
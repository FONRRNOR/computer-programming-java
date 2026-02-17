import java.util.*;
public class MinxMaxNumber {
    public static void main(String[] args) {
        java.util.Scanner input = new java.util.Scanner(System.in);
        System.out.print("Enter the number of items: ");
        int n = input.nextInt();
        int[] number = new int[n]; // create the number

        System.out.print("Enter the number : ");
        for (int i = 0; i < n; i++) {
            number[i] = input.nextInt();
        }
        printArray(number);
        findMax(number);
        findMin(number);
    }

    // show number
    public static void printArray(int[] number) {
        int n = number.length;
        for (int i = 0; i < n; i++) {
            System.out.println("number is " + number[i]);
        }
    }

    // find the Maximum
    public static void findMax(int[] number) {
        int max = 0 ;
        int n  = number.length;
        for (int i = 0 ; i < n ; i++ ){
            if( i == 0 ){
                max = number[i];
            }
            if(number[i] > max){
                max = number[i];
            }
        }
        System.out.println("Maximum Number is " + max);
    }
    
     // find the Minimum
    public static void findMin(int[] number) {
        int min = 0 ;
        int n  = number.length;
        for (int i = 0 ; i < n ; i++ ){
            if( i == 0 ){
                min = number[i];
            }
            if(number[i] < min){
                min = number[i];
            }
        }
        System.out.println("Minimum Number is " + min);
    }
}
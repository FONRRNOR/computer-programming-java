import java.util.*;
    public class MinxMax {
        public static void main(String[] args) {
        java.util.Scanner input = new java.util.Scanner(System.in);
        System.out.print("Enter the number of items: ");
        int n = input.nextInt();
        int[] number = new int[n];
        int min = 0;
        int max = 0;

        System.out.print("Enter the number : ");
        for(int i = 0; i < n; i++){
            number[i] = input.nextInt();

            if(i == 0){
                max = number[i];
                min = number[i];
            }
            if (number[i] > max){
                max = number[i];
            }
            if (number[i] < min){
                min = number[i];
            }
        }
        System.out.println("Max Number is " + max);
        System.out.println("Min Number is " + min);
        }
    }
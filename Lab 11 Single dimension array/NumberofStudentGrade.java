import java.util.Random;
import java.util.Scanner;
    public class NumberofStudentGrade {
        public static void main(String[] args) {
            
            int [] studentScore = new int [100];
            Random n = new Random();
            int countA = 0;
            int countB = 0;
            int countC = 0;
            int countD = 0;
            int countF = 0;

            for (int i = 0; i < 100; i++){
                studentScore[i] = n.nextInt(100);
                if(studentScore[i] > 79){
                    countA++;
                }
                else if(studentScore[i] > 69){
                    countB++;
                }
                else if(studentScore[i] > 59){
                    countC++;
                }
                else if(studentScore[i] > 49){
                    countD++;
                }
                else {
                    countF++;
                }
            }
        System.out.println("Student got A >> " + countA);
        System.out.println("Student got B >> " + countB);
        System.out.println("Student got C >> " + countC);
        System.out.println("Student got D >> " + countD);
        System.out.println("Student got F >> " + countF);
    }
}
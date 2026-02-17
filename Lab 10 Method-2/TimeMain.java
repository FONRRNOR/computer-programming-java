import java.util.Scanner;
public class TimeMain {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        //System.out.println("Enter time in Milliseconds : ");
        //System.out.println(convertMillis(input.nextLong()));

        System.out.print("Enter time in Milliseconds : ");
        String result = convertMillis(input.nextLong());
        System.out.println(result); //rersult เก็บค่าไว้ใช้ต่อได้
    }
    
    public static String convertMillis(long millis) {
        long hour ;
        long minute ;
        long second ;
         //process
        hour = millis / (1000 * 60 * 60); //find hour
        millis = millis % (1000 * 60 * 60); //หาค่า millis ที่เหลือจาก hour
        minute = millis / (1000 * 60); //เอาเศษเหลือจาก hour มาใช้หา minute
        millis = millis % (1000 * 60); //หาค่า millis ที่เหลือจาก minute
        second = millis / (1000) ; //เอาเศษเหลือจาก minute มาใช้หาค่า second

        return hour+":"+minute+":"+second;
    }
}
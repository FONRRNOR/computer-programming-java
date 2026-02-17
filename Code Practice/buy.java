import java.util.Scanner;
    public class buy {
        public static void main(String[] args) {
           
            int M = 1;
            double PM = 6.0;
            int F = 2;
            double PF = 3.0;
            int C = 3;
            double PC = 4.5;
            int E = 4;
            double PE = 1.0;
            int V = 5;
            double PV = 0.5;
            int W = 6;
            double PW = 1.0;
            

            Scanner input = new Scanner(System.in);
            System.out.println("6 object \n1.Meat 6$ \n2.Fish 3$ \n3.Chicken 4.5$ \n4.Egg 1$ \n5.Veg 0.5$ \n6.Water 1$");
            System.out.print("Buy the object : ");
            int object = input.nextInt();
            if (object > 6){
                System.out.print("Pls select in 1-6 ");
            }
            System.out.print("money : ");
            double money = input.nextDouble();
           
            if (object == 1){
                if (money >= PM) {
                    System.out.print("Thank for buying, is the change :" + (money-PM));
                } else if (money < PM) {
                    System.out.print("You cann't buy give more : " + (6.0-money));
                }
            }
             if (object == 2){
                if (money >= PF) {
                    System.out.print("Thank for buying, is the change :" + (money-PF));
                } else if (money < PF) {
                    System.out.print("You cann't buy give more : " + (3.0-money));
                }
            }
             if (object == 3){
                if (money >= PC) {
                    System.out.print("Thank for buying, is the change :" + (money-PC));
                } else if (money < PC) {
                    System.out.print("You cann't buy give more : " + (4.5-money));
                }
            }
             if (object == 4){
                if (money >= PE) {
                    System.out.print("Thank for buying, is the change :" + (money-PE));
                } else if (money < PE) {
                    System.out.print("You cann't buy give more : " + (1.0-money));
                }
            }
             if (object == 5){
                if (money >= PV) {
                    System.out.print("Thank for buying, is the change :" + (money-PV));
                } else if (money < PV) {
                    System.out.print("You cann't buy give more : " + (0.5-money));
                }
            }
             if (object == 6){
                if (money >= PW) {
                    System.out.print("Thank for buying, is the change :" + (money-PW));
                } else if (money < PW) {
                    System.out.print("You cann't buy give more : " + (1.0-money));
                }
            }
            
        }
    }
    
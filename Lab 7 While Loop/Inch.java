class Inch {
    public static void main(String[] args) {
        int i = 1;
        double inch;

        while (i < 200) {
            
            if (i == 1){
                System.out.print(" "+i);
                inch = i * 2.54;
                System.out.println(" " + inch);
            }
            else if (i % 2 == 1) {
                System.out.print(" "+i);
                inch = i * 2.54;
                System.out.println(" " + inch);
            }
            i += 1;
        }
    }
}
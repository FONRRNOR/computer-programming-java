public class Pyramid {
    public static void main(String[] args) {
        int rows = 8;
        int space;
        int ans;

        for (int i = 1; i <= rows; i++) {
            for (space = 0; space <= rows - i; space++) {
                System.out.printf("%4s", "", args);
            }

            for (int j = 0; j < i; j++) {
                ans = (int) Math.pow(2, j);
                System.out.printf("%4d", ans);
            }

            for (int k = i-2; k >= 0; k--) {
                ans = (int) Math.pow(2, k);
                System.out.printf("%4d", ans);
            }

            System.out.println();
        }

    }
}
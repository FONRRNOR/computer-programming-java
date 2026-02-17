public class PerfectNumber {
    public static boolean isPerfect(int number) {
        if (number <= 1) {
            return false; // Perfect numbers are defined for positive integers greater than 1.
        }

        int sum = 1; // Start with 1 because all numbers are divisible by 1.
        for (int i = 2; i * i <= number; i++) {
            if (number % i == 0) {
                sum += i;
                if (i != number / i) {
                    sum += number / i;
                }
            }
        }

        return sum == number;
    }

    public static void main(String[] args) {
        int count = 0;
        for (int i = 2; i < 10000; i++) {
            if (isPerfect(i)) {
                System.out.println(i + " is a perfect number.");
                count++;
            }
        }
        System.out.println("There are " + count +
                " perfect numbers less than 10000.");
    }
}
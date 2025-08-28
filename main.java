import java.util.Scanner;

public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        if (isPrime(n)) {
            System.out.println("Prime");
        } else {
            System.out.println("Not Prime");
        }
    }

    public static boolean isPrime(int n) {
        // Numbers <= 1 are not prime
        if (n <= 1) return false;

        // 2 is prime
        if (n == 2) return true;

        // Even numbers greater than 2 are not prime
        if (n % 2 == 0) return false;

        // Check only odd divisors up to sqrt(n)
        for (int i = 3; i <= Math.sqrt(n); i += 2) {
            if (n % i == 0) return false;
        }
        return true;
    }
}

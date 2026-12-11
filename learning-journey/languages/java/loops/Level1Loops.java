import java.util.*;

/** Level 1 loop basics. Run: javac Level1Loops.java && java Level1Loops */
public class Level1Loops {

    static void printUpTo(int n) {
        for (int i = 1; i <= n; i++) {
            System.out.print(i + " ");
        }
        System.out.println();
    }
    // printUpTo(5)  ->  1 2 3 4 5

    static void printDown(int n) {
        for (int i = n; i >= 1; i--) {
            System.out.print(i + " ");
        }
        System.out.println();
    }
    // printDown(5)  ->  5 4 3 2 1

    static void printEvens(int n) {
        for (int i = 2; i <= n; i += 2) {
            System.out.print(i + " ");
        }
        System.out.println();
    }
    // printEvens(10)  ->  2 4 6 8 10

    static void table(int n) {
        for (int i = 1; i <= 10; i++) {
            System.out.println(n + " x " + i + " = " + (n * i));
        }
    }
    // table(7)  ->  7 x 1 = 7 ... 7 x 10 = 70

    static long sumN(int n) {
        long sum = 0;
        for (int i = 1; i <= n; i++) {
            sum += i;
        }
        return sum;
    }
    // sumN(10)  ->  55

    static long factorial(int n) {
        long fact = 1;
        for (int i = 2; i <= n; i++) {
            fact *= i;
        }
        return fact;
    }
    // factorial(5)  ->  120

    static void sumAndAverage() {
        Scanner sc = new Scanner(System.in);
        System.out.print("How many numbers? ");
        int n = sc.nextInt();
        double sum = 0;
        for (int i = 1; i <= n; i++) {
            System.out.print("Enter number " + i + ": ");
            sum += sc.nextDouble();
        }
        System.out.println("Sum     = " + sum);
        System.out.println("Average = " + (sum / n));
    }
    // Input: 3, then 10 20 30  ->  Sum = 60.0, Average = 20.0

    static int countDivisible(int from, int to) {
        int count = 0;
        for (int i = from; i <= to; i++) {
            if (i % 3 == 0 || i % 5 == 0) {
                count++;
            }
        }
        return count;
    }
    // countDivisible(1, 15)  ->  7   (3, 5, 6, 9, 10, 12, 15)

    public static void main(String[] args) {
        printUpTo(5);
        printDown(5);
        printEvens(10);
        table(7);
        System.out.println("Sum 1..10 = " + sumN(10));
        System.out.println("5! = " + factorial(5));
        System.out.println("Divisible by 3 or 5 in 1..15: " + countDivisible(1, 15));
        // sumAndAverage();   // uncomment to try keyboard input
    }
}

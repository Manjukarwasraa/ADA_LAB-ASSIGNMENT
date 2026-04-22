import java.util.Scanner;

class FibonacciRecursive {

    static int step = 0;

    static int fib(int n) {

        step++;   // count each recursive call

        if(n <= 1) {
            return n;
        }

        return fib(n - 1) + fib(n - 2);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter term: ");
        int n = sc.nextInt();

        int result = fib(n);

        System.out.println("Fibonacci value = " + result);
        System.out.println("Steps = " + step);

        sc.close();
    }
}
import java.util.Scanner;

class FactorialIterative {

    static int step = 0;

    static int factorial(int n) {
        int fact = 1;

        for (int i = 1; i <= n; i++) {
            fact = fact * i;
            step++;   // count only multiplication
        }

        return fact;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number: ");
        int n = sc.nextInt();

        int result = factorial(n);

        System.out.println("Factorial = " + result);
        System.out.println("Steps = " + step);

        sc.close();
    }
}
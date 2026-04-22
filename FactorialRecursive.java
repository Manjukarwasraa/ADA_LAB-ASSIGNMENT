import java.util.Scanner;

class FactorialRecursive {

    static int step = 0;

    static int factorial(int n) {

        step++;   // count each recursive call as one main step

        if (n == 0 || n == 1) {
            return 1;
        }

        return n * factorial(n - 1);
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
import java.util.Scanner;

class FibonacciIterative {

    static int step = 0;

    static void fibonacci(int n) {

        int a = 0, b = 1;

        System.out.print("Series: ");

        for(int i = 1; i <= n; i++) {
            System.out.print(a + " ");
            int next = a + b;
            a = b;
            b = next;

            step++;   
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of terms: ");
        int n = sc.nextInt();

        fibonacci(n);

        System.out.println("\nSteps = " + step);

        sc.close();
    }
}

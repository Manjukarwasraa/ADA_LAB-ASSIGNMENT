public class FactorialRecursive {
    static int step = 0;
    static int factorial(int n) {
        step++;                  
        if (n == 0) {
            step++;              
            return 1;
        }
        step++;                  
        return n * factorial(n - 1);
    }
    public static void main(String[] args) {
        int n = 5;
        int result = factorial(n);
        System.out.println("Factorial = " + result);
        System.out.println("Steps = " + step);
    }
}


class FibonacciRecursiveStep {
    static int step = 0;
    static int fib(int n) {
        step++;                 
        if (n == 0 || n == 1)
            return n;
        return fib(n - 1) + fib(n - 2);
    }
    public static void main(String[] args) {
        int n = 4;
        int result = fib(n);
        System.out.println("Fibonacci(" + n + ") = " + result);
        System.out.println("Steps = " + step);
    }
}


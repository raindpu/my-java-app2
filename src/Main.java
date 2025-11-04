public class Main {
    public static int fibonacci(int n) {
        if (n <= 1) {
            return n;
        }
        return fibonacci(n - 1) + fibonacci(n - 2);
    }
    
    public static void printFibonacciSequence(int count) {
        System.out.println("Fibonacci sequence for " + count + " numbers:");
        for (int i = 0; i < count; i++) {
            System.out.print(fibonacci(i) + " ");
        }
        System.out.println();
    }
    
    public static void main(String[] args) {
        int n = 10;
        
        System.out.println("Computing Fibonacci numbers...");
        printFibonacciSequence(n);
        
        // Test individual fibonacci numbers
        System.out.println("\nIndividual results:");
        System.out.println("fibonacci(5) = " + fibonacci(5));
        System.out.println("fibonacci(7) = " + fibonacci(7));
        System.out.println("fibonacci(10) = " + fibonacci(10));
    }
}
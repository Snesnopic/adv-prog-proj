public class Factorial {
    
    // standard runtime implementation
    public static int calculate(int n) {
        if (n <= 1) return 1;
        return n * calculate(n - 1);
    }

    public static void main(String[] args) {
        // computation happens at runtime
        int result = calculate(5);
        System.out.println(result);
    }
}
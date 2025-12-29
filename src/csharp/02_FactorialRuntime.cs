using System;

class Program {
    
    // standard runtime implementation
    static int Calculate(int n) {
        if (n <= 1) return 1;
        return n * Calculate(n - 1);
    }

    static void Main() {
        // computation happens at runtime
        int result = Calculate(5);
        Console.WriteLine(result);
    }
}
using System;

class A {
    public void Process() { Console.WriteLine("Processing A"); }
}

class B {
    public void Process() { Console.WriteLine("Processing B"); }
}

class Program {
    
    // ATTEMPT 1: Generics (FAIL)
    // Compiler error: 'T' does not contain a definition for 'Process'
    /*
    static void RunProcess<T>(T item) {
        item.Process(); 
    }
    */

    // ATTEMPT 2: Dynamic (Runtime dispatch)
    // This bypasses compile-time checking and resolves symbols at runtime (Duck typing at runtime)
    static void RunProcessDynamic(dynamic item) {
        item.Process(); // Compiles, but risks runtime crash if method missing
    }

    static void Main() {
        A a = new A();
        B b = new B();

        RunProcessDynamic(a);
        RunProcessDynamic(b);
    }
}
class A {
    public void process() { System.out.println("Processing A"); }
}

class B {
    public void process() { System.out.println("Processing B"); }
}

public class Main {
    
    // ATTEMPT 1: Generics (FAIL)
    // The compiler treats 'T' as 'Object'. Object has no process() method.
    // There is no way to say "T must have a method process()" without an interface.
    /*
    public static <T> void runProcess(T item) {
        item.process(); // COMPILATION ERROR
    }
    */

    // ATTEMPT 2: The only "Generic" way without interfaces is Reflection (Runtime)
    public static void runProcessReflection(Object item) {
        try {
            item.getClass().getMethod("process").invoke(item);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        A a = new A();
        B b = new B();
        
        // Works, but extremely slow and unsafe compared to C++
        runProcessReflection(a);
        runProcessReflection(b);
    }
}
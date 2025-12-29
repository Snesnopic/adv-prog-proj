using System;

class Wrapper<T> {
    private T value;

    public Wrapper(T v) {
        this.value = v;
    }

    public T Get() {
        return value;
    }
}

class Program {
    static void Main() {
        // instantiate wrapper for int
        Wrapper<int> intWrapper = new Wrapper<int>(42);

        // instantiate wrapper for float
        Wrapper<float> floatWrapper = new Wrapper<float>(3.14f);

        // call get on both instances
        Console.WriteLine(intWrapper.Get());
        Console.WriteLine(floatWrapper.Get());
    }
}
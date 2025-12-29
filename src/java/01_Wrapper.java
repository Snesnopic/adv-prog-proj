class Wrapper<T> {
    private T value;

    public Wrapper(T value) {
        this.value = value;
    }

    public T get() {
        return value;
    }
}

public class Main {
    public static void main(String[] args) {
        // instantiate wrapper for integer (must use boxed type)
        Wrapper<Integer> intWrapper = new Wrapper<>(42);

        // instantiate wrapper for float (must use boxed type)
        Wrapper<Float> floatWrapper = new Wrapper<>(3.14f);

        // call get on both instances
        System.out.println(intWrapper.get());
        System.out.println(floatWrapper.get());
    }
}
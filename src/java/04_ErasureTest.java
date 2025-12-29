import java.util.ArrayList;

public class Main {
    public static void printContainerType(ArrayList<?> container) {
        // We inspect the runtime class of the container instance itself
        Class<?> clazz = container.getClass();
        
        System.out.println("Java Runtime Type: " + clazz.getName());
        
        // Attempting to access type parameters returns the raw type declarations, 
        // NOT the specific arguments used in this instance.
        System.out.println("Generic Parameters: " + clazz.getTypeParameters()[0].getName()); 
    }

    public static void main(String[] args) {
        // Instantiate a list specifically for Strings
        ArrayList<String> stringList = new ArrayList<>();
        
        printContainerType(stringList);
    }
}
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

/*
 * created by user
 * demonstration of signature attribute reflection
 */
public class TestClass {

    // 1. generic field
    public List<String> myStringList;

    // 2. method returning generic
    public List<Integer> getNumbers() {
        return new ArrayList<>();
    }

    public static void main(String[] args) throws Exception {
        System.out.println("--- STRUCTURAL REFLECTION ---");
        
        // inspect field
        Field field = TestClass.class.getField("myStringList");
        System.out.println("Field: " + field.getName());
        System.out.println("Raw Type: " + field.getType()); // erases to interface java.util.List
        System.out.println("Generic Type: " + field.getGenericType()); // preserves java.util.List<java.lang.String>
        
        // inspect method return type
        Method method = TestClass.class.getMethod("getNumbers");
        System.out.println("\nMethod: " + method.getName());
        System.out.println("Generic Return: " + method.getGenericReturnType());

        System.out.println("\n--- ANONYMOUS SUBCLASS PATTERN (GSON TRICK) ---");

        // case A: standard instantiation
        // type info is completely lost because we are just using the raw class definition of ArrayList
        List<String> standardList = new ArrayList<>();
        printSuperclassType("Standard ArrayList", standardList);

        // case B: anonymous subclass
        // we are defining a NEW class (TestClass$1) that explicitly extends ArrayList<String>.
        // this 'extends' relationship is baked into the new class's metadata.
        List<String> capturedList = new ArrayList<String>() {}; 
        printSuperclassType("Anonymous Subclass", capturedList);
    }

    // helper to print the generic superclass
    private static void printSuperclassType(String label, Object instance) {
        Type superType = instance.getClass().getGenericSuperclass();
        System.out.println(label + ": " + superType.getTypeName());
        
        if (superType instanceof ParameterizedType) {
            ParameterizedType pt = (ParameterizedType) superType;
            System.out.println(" -> Captured Type Argument: " + pt.getActualTypeArguments()[0]);
        } else {
            System.out.println(" -> No Type Arguments captured.");
        }
    }
}
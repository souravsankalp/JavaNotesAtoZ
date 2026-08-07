package f01;

public class JavaGenrics01GenricsMain {

public static void main(String[] args) {
        
        // 1. Create a Box specifically for Integers
		JavaGenrics01GenricsClass<Integer> integerBox = new JavaGenrics01GenricsClass<>();
        integerBox.set(123); // Safe
        // integerBox.set("Hello"); // Compile-time error! Prevents bugs early.
        int num = integerBox.get(); // No explicit type casting needed!
        
        // 2. Reuse the exact same class for Strings
        JavaGenrics01GenricsClass<String> stringBox = new JavaGenrics01GenricsClass<>();
        stringBox.set("Java Back-End");
        String text = stringBox.get();
        
        System.out.println("Integer Value: " + num);
        System.out.println("String Value: " + text);
    }
}

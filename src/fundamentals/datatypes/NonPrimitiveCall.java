package fundamentals.datatypes;

public class NonPrimitiveCall {
    public static void main(String[] args) {
        // String (non-primitive object)
        String name = "John";
        System.out.println("String length: " + name.length());
        System.out.println("Uppercase: " + name.toUpperCase());

        // Wrapper class Integer (object version of int)
        Integer num = 20;
        System.out.println("Integer toString: " + num.toString());
        System.out.println("CompareTo 15: " + num.compareTo(15));

        // Math class (static methods)
        int x = 16;
        double squareRoot = Math.sqrt(x);
        System.out.println("Square root of 16: " + squareRoot);
    }
}
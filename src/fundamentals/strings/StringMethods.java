package fundamentals.strings;

public class StringMethods {
    public static void main(String[] args){
        String text = " GOAT in Programming! ";
        String secondText = "GOAT in Persistence";

        System.out.println("The length of the text is: " + text.length());
        System.out.println("Uppercase: " + text.toUpperCase());
        System.out.println("Lowercase: " + text.toLowerCase());
        System.out.println("Locate Programming: " + text.indexOf("Programming"));
        System.out.println("Locate G: " + text.charAt(1));
        System.out.println("Locate T: " + text.charAt(4));
        System.out.println("Compare: " + (text.equals(secondText)));
        System.out.println("Text 1 before: ["+ text + "]");
        System.out.println("Text 1 after: [" + text.trim() + "]");
    }
}

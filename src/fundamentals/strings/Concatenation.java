package fundamentals.strings;

public class Concatenation {
    public static void main(String[] args){
        String firstName = "John Cedrick ";
        String lastName = "Asad";
        String fullName = firstName.concat(lastName);
        int age = 25;

        System.out.println("I am " + firstName + lastName + " " + age + " years old!");
        System.out.println(fullName);
    }
}

package fundamentals.Intro;

public class PrintAndMultipleVariables {
    public static void main(String[] args){
        int age = 25;
        String firstName = "John ", secondName = "Cedrick", lastName = "Asad";
        String fullName = firstName + secondName + lastName;

        System.out.println(fullName);

        System.out.print("I'm John Cedrick ");
        System.out.print(age + " years old!");
    }
}

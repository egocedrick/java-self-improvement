package fundamentals.datatypes;

public class VarKeyword {
    public static void main(String[] args){
        var name = "John Cedrick";
        var age = 25;
        var course = "ICT - Education";
        var myMiddleInitial = 'O';
        var successful = true;
        var myAverage = 1.67f;

        System.out.print("My name is: " + name);
        System.out.println(" " + age + " years old! ");
        System.out.print("My middle initial is: " + myMiddleInitial);
        System.out.print(" Graduate in course of " + course);
        System.out.println(" with the average of " + myAverage);

        System.out.println("Do I succeeded? " + successful);
    }
}

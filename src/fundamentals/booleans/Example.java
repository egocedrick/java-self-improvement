package fundamentals.booleans;

public class Example {
    public static void main(String[] args){
        int myAge = 25;
        int voteAge = 18;

        System.out.println("Does my age " + myAge + " is legal to vote? " + (myAge >= voteAge));

        if (myAge >= voteAge){
            System.out.println("You're allowed to vote.");
        }else{
            System.out.println("You're too young to vote.");
        }
    }
}

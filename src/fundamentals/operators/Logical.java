package fundamentals.operators;

public class Logical {
    public static void main(String[] args){
        boolean userName = true;
        boolean passWord = true;

        System.out.println("Correct username and password.  " + (userName && passWord) );
        System.out.println("Incorrect username! " + (!userName));
        System.out.println("Incorrect password! " + (!passWord));
        System.out.println("Correct username. " + (userName || !passWord));
        System.out.println("Correct password. " + (!userName || passWord));
        System.out.println("Incorrect username and password! " + (!userName && !passWord));
    }
}

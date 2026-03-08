package fundamentals.math;

public class SpecialMath {
    public static void main(String[] args){

        System.out.println("Maximum: " + Math.max(5, 10));
        System.out.println("Minimum: " + Math.min(5, 10));

        System.out.println("Square root: " + Math.sqrt(100));

        System.out.println("Absolute Positive: " + Math.abs(-1.27));
        System.out.println("Power of: " + Math.pow(5, 2));

        System.out.println("\nRound up");
        System.out.println(Math.round(4.5));

        System.out.println("\nCeil");
        System.out.println("Positive: " + Math.ceil(4.6));
        System.out.println("Negative: " + Math.ceil(-4.6));

        System.out.println("\nFloor");
        System.out.println("Positive: " + Math.floor(4.6));
        System.out.println("Negative: " + Math.floor(-4.6));

        System.out.println("\nRandom number");
        System.out.println(Math.random());

        System.out.println("\nConfigured Random Number");
        int randomNum = (int)(Math.random() * 100);
        System.out.println(randomNum);
    }
}

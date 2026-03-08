package conditions;

public class IfStatement {
    public static void main(String[] args){
        boolean isPlaying = true;

        if (isPlaying){
            System.out.println("Player is online.");
        }

        int x = 50;
        int y = 25;

        if (x > y){
            System.out.println(x > y);
        }

        if (50 > 25){
            System.out.println("50 is greater than 25");
        }

        boolean isLightsOn = false;

        if (isLightsOn){
            System.out.println("The light is on."); // Not printed
        }

        System.out.println("This will print since isLightsOn is false and inserted in true block!");
    }
}

package conditions;

public class ShortHandIfElse {
    public static void main(String[] args){
        int time = 12;
        String result = (time < 18) ? "Good morning" : "Good evening";
        System.out.println(result);

        int meal = 20;
        String output = (meal < 12) ? "Breakfast"
                : (meal < 18) ? "Lunch"
                : "Dinner";
        System.out.println(output);
    }
}

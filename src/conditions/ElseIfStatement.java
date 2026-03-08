package conditions;

public class ElseIfStatement {
    public static void main(String[] args){
        int meal = 13;

        if (meal <= 9){
            System.out.println("Breakfast");
        } else if (meal <= 15) {
            System.out.println("Lunch");
        } else if (meal <= 24) {
            System.out.println("Dinner");
        }
    }
}

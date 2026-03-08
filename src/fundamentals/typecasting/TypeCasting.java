package fundamentals.typecasting;

public class TypeCasting {
    public static void main(String[] args){
        int numberOfItems = 150;
        int userScore = 105;

        double percentage = (double) numberOfItems / userScore * 100.0d;

        System.out.println("Number of items " + numberOfItems);
        System.out.println("Score of user " + userScore);
        System.out.println("Total percentage of a user is " + percentage);
    }
}

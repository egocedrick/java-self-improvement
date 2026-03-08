package fundamentals.booleans;

public class JavaBoolean {
    public static void main(String[] args){
        boolean sad = false;
        boolean satisfied = false;
        boolean contented = true;

        System.out.println("Are you happy? " + sad);
        System.out.println("Are you satisfied? " + satisfied);
        System.out.println("But are you contented? " + contented);


        int x = 10;
        int y = 20;

        System.out.println(x > y);
        System.out.println(x < 10);
        System.out.println(x == y);
        System.out.println(10 == 12);

        boolean isGreater = y > x;
        boolean isLess = x < y;

        System.out.println(isGreater);
        System.out.println(isLess);
    }
}

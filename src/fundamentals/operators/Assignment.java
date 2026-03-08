package fundamentals.operators;

public class Assignment {
    public static void main(String[] args){

        double sample = 100d;
        sample += 50;
        System.out.println(sample);

        sample -= 50;
        System.out.println(sample);

        sample *= 2;
        System.out.println(sample);

        sample /=3;
        System.out.println(sample);

        sample %= 3;
        System.out.println(sample);

        int sample1 = 100;
        sample1 &= 3;
        System.out.println(sample1);

        sample1 ^= 5;
        System.out.println(sample1);

        sample1 |= 3;
        System.out.println(sample1);

        sample1 >>= 3;
        System.out.println(sample1);

        int sample2 = 120;
        sample2 <<= 3;
        System.out.println(sample2);
    }
}

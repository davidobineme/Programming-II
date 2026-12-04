public class Operators {
    public static void main(String[] args) {
        int a = 15, b = 10, c = 5;
        System.out.println(a + b);
        System.out.println(b - c);
        System.out.println(a * b);
        System.out.println(b / c);
        System.out.println(a % c);

        double x = 10, y = 3;
        System.out.println(x / y);
        int count = 5;
        count++;
        System.out.println(count);


        int total = 15;
        total += 5;
        System.out.println(total);
        total -= 5;
        System.out.println(total);
        total *= 5;
        System.out.println(total);
        total /= 5;
        System.out.println(total);


        int q = 13, w = 17;
        System.out.println(q == w);
        System.out.println(q != w);
        System.out.println(q > w);
        System.out.println(q > 7);
        int age = 20;

        boolean hasId = true;
        System.out.println(age >= 18 && hasId);
        System.out.println(age < 18 || hasId);
        System.out.println(!hasId);
        int score = 72;
        boolean passed = score >= 60 && score <= 100;
        System.out.println(passed);
    }
}

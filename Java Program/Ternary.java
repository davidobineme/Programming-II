public class Ternary {
    public static void main(String[] args) {
        int x = 12, y = 15;
        int max = (x > y) ? x : y;
        System.out.println(max);

        int n = -5;
        int absolute = (n < 0) ? -n : n;
        System.out.println(absolute);
    }
}

import java.util.*;

public class Fibonnaci {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("How many Fibonacci numbers do you want?");
        int num = scanner.nextInt();

        int first = 0;
        int second = 1;

        for (int i = 0; i < num; i++) {
            System.out.println(first + " ");

            int nextnum = first + second;
            first = second;
            second = nextnum;
        }
        
        scanner.close();
    }
}

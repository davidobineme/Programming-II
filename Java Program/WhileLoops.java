import java.util.*;

public class WhileLoops {
    public static void main(String[] args) {
        
        int x = 2;
        while (x <= 5) {
            System.out.println(x);
            x++;
        }
        Scanner scanner = new Scanner(System.in);
        System.out.println("Type in a number below 10");
        int num = scanner.nextInt();

        while (num <= 10) {
            System.out.println(num);
            num++;
        }

        System.out.println("How many seconds to liftoff?");
        int liftoff = scanner.nextInt();
        
        while (liftoff > 0) {
            System.out.println(liftoff);
            liftoff--;
        }
        System.out.println("Liftoff!!");

        int digit = 15;
        do {
        System.out.println(digit);
        num++;
        } while (digit < 7);
    }
}
 
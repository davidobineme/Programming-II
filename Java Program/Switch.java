public class Switch {
    public static void main(String[] args) {
        int score = 89;
        if (score >= 60) {
            System.out.println("Pass");
        } else {
            System.out.println("Fail");
        }

        int item = 3;
        String name;

        switch (item) {
            case 1 -> name = "Item 1";
            case 2 -> name = "Item 2";
            case 3 -> name = "Item 3";
            case 4 -> name = "Item 4";
            case 5 -> name = "Item 5";
            default -> name = "Unavailable";
        }
        System.out.println(name);

        String availability = (item >= 1 && item <= 5) ? "Available" : "Unavailable";

        System.out.println(name);
        System.out.println(availability);

        if (item >= 0) {
            System.out.println("This number is positive");
        } else {
            System.out.println("This number is negative");
        }
    }
}

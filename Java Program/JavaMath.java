public class JavaMath {
    public static void main(String[] args) {
    

        System.out.println("FOOTBALL TRAINING MATH CALCULATOR");

        // Find the difference between two weights
        int currentWeight = 315;
        int goalWeight = 290;
        int difference = Math.abs(currentWeight - goalWeight);
        System.out.println("Weight difference: " + difference + " lbs");

        // Calculate the area of a square training space
        double side = 10;
        double area = Math.pow(side, 2);
        System.out.println("Training area: " + area + " square feet");

        // Find the square root of a number
        double root = Math.sqrt(144);
        System.out.println("Square root of 144: " + root);

        // Compare two players' lifting weights
        int player1 = 400;
        int player2 = 460;
        System.out.println("Highest lift: " + Math.max(player1, player2) + " lbs");
        System.out.println("Lowest lift: " + Math.min(player1, player2) + " lbs");

        // Round an average training score
        double score = 87.6;
        System.out.println("Rounded score: " + Math.round(score));


        // Generate a random training drill number
        int drill = (int) (Math.random() * 5) + 1;
        System.out.println("Today's training drill number: " + drill);
    }
}

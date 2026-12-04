import java.util.Scanner;

public class TempAdvisory {
    public static void main(String[] args) {
        /* Create a program that accepts a temperature and a menu selection representing the temperature scale:
        
        1 = Celsius, 2 = Fahrenheit, 3 = Kelvin.
        Use switch/match-case to display the name of the selected scale. 
        Then use a ternary/shorthand conditional to classify the entered temperature as “Low” or “Not Low” using 
        a threshold you define and clearly document.
        Your program must handle an invalid menu selection with the default/wildcard case.*/


        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the temperature:");
        double temperature = scanner.nextDouble();

        System.out.println("Choose the temperature scale:");
        System.out.println("1. Celsius");
        System.out.println("2. Fahrenheit");
        System.out.println("3. Kelvin");

        int choice = scanner.nextInt();

        String scale;
        double lowThreshold;

         switch (choice) {
            case 1 -> {
                scale = "Celsius";
                lowThreshold = 0;
            }

            case 2 -> {
                scale = "Fahrenheit";
                lowThreshold = 32;
            }

            case 3 -> {
                scale = "Kelvin";
                lowThreshold = 273.15;
            }

            default -> {
                scale = "Invalid";
                lowThreshold = 0;
            }
        }

        if (choice >= 1 && choice <= 3) {

            // Low means below the freezing point of water
            String status = (temperature < lowThreshold) ? "Low" : "Not Low";

            System.out.println("Scale: " + scale);
            System.out.println("Temperature Status: " + status);

        } else {
            System.out.println("Invalid menu selection.");
        }
    }
}

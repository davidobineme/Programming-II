import java.util.Scanner;

public class StudentStatus {
    public static void main(String[] args) {
        /*Write a program that:
        
        Asks the user for a student's numeric score and a menu choice from 1–3.
        Uses a ternary/shorthand conditional to assign “Pass” or “Fail” based on whether the score is at least 60.
        Uses switch/match-case to convert the menu choice to one of three services: “Tutoring”, “Lab”, or “Advising”.
        Displays the selected service and the student's status. */
        
        Scanner scanner = new Scanner(System.in);
     
        System.out.println("What is your score? ");
        int num = scanner.nextInt();

        String score = (num >= 60) ? "Pass" : "Fail" ;
        System.out.println(score);
        
        String service;
        int num2;
        do{
            System.out.println("Choose a Service from 1-3.");
            num2 = scanner.nextInt();

            switch(num2){
                case 1 -> service = "Tutoring";
                case 2 -> service = "Lab";
                case 3 -> service = "Advising";
                default -> {
                    service = "Invalid";
                    System.out.println("Invalid choice. Please try again");
                }
            }
        } while (num2 < 1 || num2 > 3);
        
        System.out.println("Service: " + service);
        System.out.println("Status: " + score);
    }
}
 
import java.util.Scanner;

public class VotingEligibility {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Get citizenship
        System.out.print("Enter your citizenship: ");
        String citizenship = scanner.nextLine();

        // Get age
        System.out.print("Enter your age: ");
        int age = scanner.nextInt();

        // Check eligibility
        if (citizenship.equalsIgnoreCase("Indian") && age >= 18) {
            System.out.println("You are eligible to vote.");
        } else {
            System.out.println("You are NOT eligible to vote.");
        }

        scanner.close();
    }
}

    


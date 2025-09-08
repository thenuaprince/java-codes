import java.util.Scanner;

public class GreetingByTime {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter hour (0 to 23): ");
    
        if (scanner.hasNextInt()) {
            int hour = scanner.nextInt();

            if (hour >= 0 && hour < 12) {
                System.out.println("Good Morning.");
            } else if (hour >= 12 && hour < 18) {
                System.out.println("Good Afternoon.");
            } else if (hour >= 18 && hour < 24) {
                System.out.println("Good Evening.");
            } else {
                System.out.println("Wrong Time.");
            }
        } else {
            System.out.println("Wrong Time.");
        }

        scanner.close();
    }
}

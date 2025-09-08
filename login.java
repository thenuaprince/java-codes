import java.util.Scanner;

public class login {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String correctPassword = "4545";
        int attempts = 0;
        boolean loggedIn = false;

        while (attempts < 4) {
            System.out.print("Enter password: ");
            String password = sc.nextLine();

            if (password.equals(correctPassword)) {
                System.out.println("You have logged in");
                loggedIn = true;
                break;
            } else {
                attempts++;
                if (attempts == 4) {
                    System.out.println("Limit reached");
                } else {
                    System.out.println("Incorrect password, try again. Attempts left: " + (4 - attempts));
                }
            }
        }

        sc.close();
    }
}
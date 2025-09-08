import java.util.Scanner;

public class ArmstrongCheck {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = scanner.nextInt();
        scanner.close();

        int originalNum = num;
        int sum = 0;

        // Count digits
        int digits = String.valueOf(num).length();

        while (num != 0) {
            int digit = num % 10; // get last digit
            sum += Math.pow(digit, digits); // raise to power and add to sum
            num /= 10; // remove last digit
        }

        if (sum == originalNum) {
            System.out.println(originalNum + " is an Armstrong number.");
        } else {
            System.out.println(originalNum + " is not an Armstrong number.");
        }
    }
}

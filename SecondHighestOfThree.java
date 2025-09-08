import java.util.Scanner;

public class SecondHighestOfThree {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int a = sc.nextInt();

        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        System.out.print("Enter third number: ");
        int c = sc.nextInt();

        int secondHighest;

        if ((a > b && a < c) || (a > c && a < b)) {
            secondHighest = a;
        } else if ((b > a && b < c) || (b > c && b < a)) {
            secondHighest = b;
        } else {
            secondHighest = c;
        }

        System.out.println("The second highest number is: " + secondHighest);

        sc.close();
    }
}



import java.util.Scanner;

public class lastdigit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int num1 = sc.nextInt();

        System.out.print("Enter second number: ");
        int num2 = sc.nextInt();

        System.out.print("Enter third number: ");
        int num3 = sc.nextInt();

        int last1 = num1 % 10;
        int last2 = num2 % 10;
        int last3 = num3 % 10;

        boolean sameLastDigit = (last1 == last2) && (last2 == last3);

      if (sameLastDigit) {
            System.out.println("true");
        } else {
            System.out.println("false");
      }
    }
}


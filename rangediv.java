import java.util.Scanner;

public class rangediv {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter start of range: ");
        int start = sc.nextInt();

        System.out.print("Enter end of range: ");
        int end = sc.nextInt();

        System.out.print("Enter divisor: ");
        int divisor = sc.nextInt();

        System.out.println("Numbers divisible by " + divisor + " in range " + start + " to " + end + ":");
        for (int i = start; i <= end; i++) {
            if (i % divisor == 0) {
                System.out.println(i);
            }
        }
        sc.close();
    }
}
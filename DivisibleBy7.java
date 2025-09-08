import java.util.Scanner;

public class DivisibleBy7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

       
        System.out.print("Enter a number: ");
        int num = sc.nextInt();

      
        if (num >= 100 && num <= 200) {
            if (num % 7 == 0) {
                System.out.println(num + " is within 100 to 200 and divisible by 7.");
            } else {
                System.out.println(num + " is within range but not divisible by 7.");
            }
        } else {
            System.out.println(num + " is not within the range of 100 to 200.");
        }

        sc.close();
    }
}


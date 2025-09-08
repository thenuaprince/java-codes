// import java.util.Scanner;

// public class pattern {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in); 
//         System.out.println("Enter a number: ");
//         int number = sc.nextInt();  

//         for (int i = 1; i <= number; i++) {
//             for (int j = 1; j <= i; j++) {
//                 System.out.print("*");
//             }
//             System.out.println();
//         }

//         sc.close(); 
//     }
// } 

// *
// **
// ***
// ****
// *****


// import java.util.Scanner;

// public class pattern {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in); 
//         System.out.println("Enter a number: ");
//         int number = sc.nextInt();  
                                
//         for (int i = number; i >= 1; i--) {
//             for (int j = 1; j <= i; j++) {
//                 System.out.print("*");
//             }
//             System.out.println();
//         }

//         sc.close(); 
//     }
// }

// *****
// ****
// ***
// **
// *

// import java.util.Scanner;

// public class pattern {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in); 
//         System.out.println("Enter a number: ");
//         int number = sc.nextInt();  

//         for (int i = 1; i <= number; i++) {
//             for (int j = 1; j <= i; j++) {
//                 System.out.print(i);
//             }
//             System.out.println();
//         }

//         sc.close(); 
//     }
// }

// 1
// 22
// 333
// 4444
// 55555

// import java.util.Scanner;

// public class pattern {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in); 
//         System.out.println("Enter a number: ");
//         int number = sc.nextInt();  

//         for (int i = 1; i <= number; i++) {
//             for (int j = 1; j <= i; j++) {
//                 System.out.print(j);
//             }
//             System.out.println();
//         }

//         sc.close(); 
//     }
// }

// 1
// 12
// 123
// 1234
// 12345
 

// import java.util.Scanner;

// public class pattern {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in); 
//         System.out.print("Enter number of rows: ");
//         int rows = sc.nextInt();

//         int num = 1;
//         for (int i = 1; i <= rows; i++) {            
//             for (int j = 1; j <= i; j++) {
//                 System.out.print(num);
//                 num++;
//             }
//             System.out.println();
//         }

//         sc.close();
//     }
// }

// 1
// 2 3
// 4 5 6
// 7 8 9 10
// 11 12 13 14 15


// import java.util.Scanner;

// public class pattern {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in); 
//         System.out.print("Enter number of rows: ");
//         int rows = sc.nextInt();

//         for (int i = 1; i <= rows; i++) {
//             for (int j = 1; j <= rows; j++) {
//                 if (j <= i) {
//                     System.out.print(j);
//                 } else {
//                     System.out.print(1);
//                 }
//             }
//             System.out.println();
//         }

//         sc.close();
//     }
// }

// 11111
// 12111
// 12311
// 12341
// 12345
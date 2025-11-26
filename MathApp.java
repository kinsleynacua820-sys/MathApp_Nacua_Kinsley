import java.util.Scanner;

public class MathApp {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n=== Math App Menu ===");
            System.out.println("1. Addition of two numbers");
            System.out.println("2. Subtraction of two numbers");
            System.out.println("3. Multiplication of two numbers");
            System.out.println("4. Division of two numbers");
            System.out.println("5. Factorial of a number");
            System.out.println("6. Power (x^y)");
            System.out.println("7. Sum of numbers 1 to N");
            System.out.println("8. Check if a number is prime");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter first number: ");
                    double a1 = sc.nextDouble();
                    System.out.print("Enter second number: ");
                    double b1 = sc.nextDouble();
                    System.out.println("Result: " + (a1 + b1));
                    break;

                case 2:
                    System.out.print("Enter first number: ");
                    double a2 = sc.nextDouble();
                    System.out.print("Enter second number: ");
                    double b2 = sc.nextDouble();
                    System.out.println("Result: " + (a2 - b2));
                    break;

                case 3:
                    System.out.print("Enter first number: ");
                    double a3 = sc.nextDouble();
                    System.out.print("Enter second number: ");
                    double b3 = sc.nextDouble();
                    System.out.println("Result: " + (a3 * b3));
                    break;

                case 4:
                    System.out.print("Enter numerator: ");
                    double num = sc.nextDouble();
                    System.out.print("Enter denominator: ");
                    double den = sc.nextDouble();

                    if (den == 0) {
                        System.out.println("Error: Cannot divide by zero.");
                    } else {
                        System.out.println("Result: " + (num / den));
                    }
                    break;

                case 5:
                    System.out.print("Enter a number: ");
                    int n = sc.nextInt();

                    if (n < 0) {
                        System.out.println("Error: Factorial of negative numbers is undefined.");
                    } else {
                        long fact = 1;
                        for (int i = 1; i <= n; i++) {
                            fact *= i;
                        }
                        System.out.println("Result: " + fact);
                    }
                    break;

                case 6:
                    System.out.print("Enter base (x): ");
                    double x = sc.nextDouble();
                    System.out.print("Enter exponent (y): ");
                    int y = sc.nextInt();
                    double power = Math.pow(x, y);
                    System.out.println("Result: " + power);
                    break;

                case 7:
                    System.out.print("Enter N: ");
                    int N = sc.nextInt();

                    if (N < 1) {
                        System.out.println("Error: N must be at least 1.");
                    } else {
                        int sum = 0;
                        for (int i = 1; i <= N; i++) sum += i;
                        System.out.println("Result: " + sum);
                    }
                    break;

                case 8:
                    System.out.print("Enter a number: ");
                    int p = sc.nextInt();

                    if (p <= 1) {
                        System.out.println("Not prime.");
                    } else {
                        boolean prime = true;
                        for (int i = 2; i <= Math.sqrt(p); i++) {
                            if (p % i == 0) {
                                prime = false;
                                break;
                            }
                        }
                        System.out.println(prime ? "The number is prime." : "The number is not prime.");
                    }
                    break;

                case 0:
                    System.out.println("Thank you for using Math App!");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }

        } while (choice != 0);
    }
}












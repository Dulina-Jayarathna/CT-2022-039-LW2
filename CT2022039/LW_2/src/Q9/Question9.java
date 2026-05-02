package Q9;

import java.util.Scanner;

public class Question9 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the principal investment (P): ");
        double p = scanner.nextDouble();

        System.out.print("Enter the annual interest rate in percent (R): ");
        double r = scanner.nextDouble();

        System.out.print("Enter the number of years (N): ");
        int n = scanner.nextInt();

        double amount = p * Math.pow(1 + (r / 100.0), n);

        System.out.printf("After %d years, your investment will grow to $%.2f\n", n, amount);

        scanner.close();
    }
}

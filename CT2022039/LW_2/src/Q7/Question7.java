package Q7;

import java.util.Scanner;

public class Question7 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your weight in kilograms (integer): ");
        int weight = scanner.nextInt();

        System.out.print("Enter your height in centimeters (integer): ");
        int height = scanner.nextInt();

        double bmi = weight / Math.pow(height / 100.0, 2);

        System.out.printf("Your BMI is: %.2f\n", bmi);

        if (bmi >= 20 && bmi <= 25) {
            System.out.println("Your weight is considered normal.");
        }

        scanner.close();
    }
}
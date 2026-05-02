package Q8;

import java.util.Scanner;

public class Question8 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the radius of the sphere: ");
        double r = scanner.nextDouble();

        double pi = 3.14;
        double volume = (4.0 / 3.0) * (pi * Math.pow(r, 3));

        System.out.printf("The volume of the sphere is: %.2f\n", volume);

        scanner.close();
    }
}

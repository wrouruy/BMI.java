import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        // init scanner for getting input from user
        Scanner scanner = new Scanner(System.in);

        // get height & weights
        System.out.print("Enter height (cm): ");
        float height = getfloat(scanner);

        System.out.print("Enter weight (kg): ");
        float weight = getfloat(scanner);

        // calculate bmi and print it
        double bmi = weight / Math.pow(height / 100.0, 2);
        System.out.printf("BMI: \033[33m%.2f\033[0m%n", bmi);

        // close scanner
        scanner.close();
    }

    public static float getfloat(Scanner scanner) {
        float inputFloat = 0;
        boolean validInput = false;

        while (!validInput) {
            try {
                inputFloat = scanner.nextFloat();
                validInput = true;
            } catch (InputMismatchException e) {
                System.out.println("Invalid data input, please try again:");
                scanner.next();
            }
        }
        return inputFloat;
    }
}


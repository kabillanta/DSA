
import java.util.Scanner;

public class DayEight {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter first number: ");
        int number1 = scanner.nextInt();
        System.out.print("Enter second number: ");
        int number2 = scanner.nextInt();
        int sum = 1;
        if (number1 > number2) {
            System.out.println("Invalid Input");
        } else {
            for (int i = number1; i < number2 + 1; i++) {
                if (i % 2 != 0) {
                    sum *= i;
                }
            }
            System.out.println("Product is " + sum);

        }

    }

}

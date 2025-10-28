import java.util.Scanner;

public class DaySixteen {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Inputs
        char flavor = sc.next().charAt(0);
        double price = sc.nextDouble();

        double discount = 0;

        if (flavor == 'V') {
            discount = 0.10;
        } else if (flavor == 'C') {
            discount = 0.15;
        } else if (flavor == 'S') {
            discount = 0.20;
        } else if (flavor == 'M') {
            discount = 0.05;
        } else {
            discount = 0.0; // No discount
        }

        double finalPrice = price - (price * discount);

        System.out.println("Final Price: " + (int)finalPrice);

        sc.close();
    }
}

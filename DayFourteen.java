import java.util.Scanner;

public class DayFourteen {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int M = sc.nextInt();
        int N = sc.nextInt();

        long product = 1;
        boolean foundOdd = false;

        if (M > N) {
            System.out.println("Invalid Range");
            System.out.println(1);
        } else {
            for (int i = M; i <= N; i++) {
                if (i % 2 != 0 && i % 5 != 0) {  // odd and not multiple of 5
                    foundOdd = true;
                    product *= i;

                    if (product > 100000) {
                        System.out.println("Product too large");
                        sc.close();
                        return;
                    }
                }
            }

            if (!foundOdd) {
                System.out.println(0);
            } else {
                System.out.println(product);
            }
        }

        sc.close();
    }
}

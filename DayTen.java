import java.util.Scanner;

public class DayTen {
    
    public static long factorial(int num) {
        long fact = 1;
        for (int i = 1; i <= num; i++) {
            fact *= i;
        }
        return fact;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input M and N
        int M = sc.nextInt();
        int N = sc.nextInt();

        long sum = 0;

        if (M > N) {
            System.out.println(0);  // or "Invalid range"
        } else {
            for (int i = M; i <= N; i++) {
                sum += factorial(i);
            }
            System.out.println(sum);
        }

        sc.close();
    }
}

public class DayTwenty {
    public static void main(String[] args) {
        // Test Case 01
        int m1 = 1, n1 = 5;
        System.out.println("Bonus = " + calculateBonus(m1, n1));

        // Test Case 02
        int m2 = 5, n2 = 10;
        System.out.println("Bonus = " + calculateBonus(m2, n2));
    }

    // Method to calculate bonus
    public static int calculateBonus(int m, int n) {
        int bonus = 0;
        for (int i = m; i <= n; i++) {
            if (i % 2 == 0) { // even number
                bonus += i * i * i; // cube
            }
        }
        return bonus;
    }
}

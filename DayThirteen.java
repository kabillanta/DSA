import java.util.Scanner;

public class DayThirteen {
        public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Inputs
        String membershipType = sc.nextLine().trim();
        int pendingBooks = sc.nextInt();
        int behaviorScore = sc.nextInt();

        String result;

        // Override conditions first
        if (pendingBooks > 5) {
            result = "Blocked";
        } else if (behaviorScore < 50) {
            result = "Counsel Required";
        } else if (membershipType.equals("Premium") && pendingBooks == 0 && behaviorScore >= 90) {
            result = "Full Access";
        } else if (membershipType.equals("Standard") && pendingBooks <= 2 && behaviorScore >= 70) {
            result = "Limited Access";
        } else {
            result = "Access Pending";
        }

        System.out.println(result);

        sc.close();
    }
}

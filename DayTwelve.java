import java.util.Scanner;

public class DayTwelve {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int option = sc.nextInt();
        System.out.println("""
                1 → Train Timings
                2 → Train Fare Details
                3 → Seat Availability
                4 → Platform Number
                5 → Exit 
                """);

        switch (option) {
            case 1 -> System.out.println("Train Timings: Train departs at 10:30 AM and arrives at 5:00 PM.");
            case 2 -> System.out.println("Train Fare Details: Sleeper - ₹300, AC - ₹800.");
            case 3 -> System.out.println("Seat Availability: 45 seats available.");
            case 4 -> System.out.println("Platform Number: Train will arrive at Platform 2.");
            case 5 -> System.out.println("Thank you! Have a safe journey");
            default -> System.out.println("Invalid option! Please choose between 1 and 5.");
        }

        sc.close();
    }
}

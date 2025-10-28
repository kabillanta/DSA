public class DayTwentyOne {
    public static void main(String[] args) {
        // Test Case 01
        System.out.println("Baggage Charge = " + calculateCharge("Economy", "Student", 22, 28));

        // Test Case 02
        System.out.println("Baggage Charge = " + calculateCharge("Business", "Senior Citizen", 65, 40));
    }

    public static int calculateCharge(String travelClass, String passengerType, int age, int baggageWeight) {
        int allowance = 0;

        // Base allowance by travel class
        if (travelClass.equalsIgnoreCase("Economy")) {
            allowance = 20;
        } else if (travelClass.equalsIgnoreCase("Business")) {
            allowance = 30;
        }

        // Extra allowance by passenger type
        if (passengerType.equalsIgnoreCase("Student")) {
            allowance += 10;
        } else if (passengerType.equalsIgnoreCase("Senior Citizen") && age >= 60) {
            allowance += 5;
        }

        // Calculate excess baggage
        if (baggageWeight > allowance) {
            int excess = baggageWeight - allowance;
            return excess * 500;  // ₹500 per kg
        } else {
            return 0; // within allowance
        }
    }
}

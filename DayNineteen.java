public class DayNineteen {
    public static void main(String[] args) {
        int[] tokens = {101, 105, 110, 98, 120};

        // 1. Total passengers
        int totalPassengers = tokens.length;

        // 2. First and Last token
        int firstToken = tokens[0];
        int lastToken = tokens[tokens.length - 1];

        // 3. Find smallest and largest token
        int smallest = tokens[0];
        int largest = tokens[0];

        for (int token : tokens) {
            if (token < smallest) {
                smallest = token;
            }
            if (token > largest) {
                largest = token;
            }
        }

        // Output
        System.out.println("Total passengers: " + totalPassengers);
        System.out.println("First token: " + firstToken);
        System.out.println("Last token: " + lastToken);
        System.out.println("Smallest token: " + smallest);
        System.out.println("Largest token: " + largest);
    }
}

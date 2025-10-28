public class DaySeventeen {
     public static void main(String[] args) {
        int[] departures = {600, 945, 1130, 1345, 1530, 1900, 2130};

        // Test Case 1
        int passengerTime1 = 945;
        findTrain(departures, passengerTime1);

        // Test Case 2
        int passengerTime2 = 1200;
        findTrain(departures, passengerTime2);
    }

    public static void findTrain(int[] departures, int passengerTime) {
        int low = 0, high = departures.length - 1;
        int resultIndex = -1;

        while (low <= high) {
            int mid = (low + high) / 2;

            if (departures[mid] == passengerTime) {
                System.out.println("Train departs exactly at " + passengerTime);
                return;
            } else if (departures[mid] < passengerTime) {
                low = mid + 1;
            } else {
                resultIndex = mid;
                high = mid - 1;
            }
        }

        if (resultIndex != -1) {
            System.out.println("Next available train is at " + departures[resultIndex]);
        } else {
            System.out.println("No trains available today");
        }
    }
}

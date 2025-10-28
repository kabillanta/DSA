import java.util.Arrays;

public class DayEighteen {
    public static void main(String[] args) {
        int[] bookIds = {42, 7, 19, 7, 3, 99};

        System.out.println("Before sorting: " + Arrays.toString(bookIds));

        int passes = 0;
        int swaps = 0;
        int n = bookIds.length;

        // Bubble Sort
        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;
            passes++;
            for (int j = 0; j < n - 1 - i; j++) {
                if (bookIds[j] > bookIds[j + 1]) {
                    // Swap
                    int temp = bookIds[j];
                    bookIds[j] = bookIds[j + 1];
                    bookIds[j + 1] = temp;
                    swaps++;
                    swapped = true;
                }
            }
            // Optimization: stop if already sorted
            if (!swapped) break;
        }

        System.out.println("After sorting:  " + Arrays.toString(bookIds));
        System.out.println("Passes: " + passes + ", Swaps: " + swaps);
    }
}

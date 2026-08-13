import java.util.Arrays;

public class wavearray {

    // Method to convert the array into a wave array
    public static void makeWave(int[] arr) {

        // Start from index 0 and move two positions at a time
        // arr.length - 1 prevents accessing an index outside the array
        for (int i = 0; i < arr.length - 1; i += 2) {

            // Store the current element temporarily
            int temp = arr[i];

            // Swap the current element with the next element
            arr[i] = arr[i + 1];

            // Put the stored element in the next position
            arr[i + 1] = temp;
        }
    }

    public static void main(String[] args) {

        // Create an integer array
        int[] arr = {1, 2, 3, 4, 5, 6};

        // Call the method to create the wave array
        makeWave(arr);

        // Print the resulting array
        System.out.println(Arrays.toString(arr));
    }
}
import java.util.Collections;
import java.util.Vector;

public class Addingone {

    // This method takes an array of digits
    // and returns the number after adding 1
    static Vector<Integer> addOne(int[] arr) {

        // Create an empty Vector to store the answer
        Vector<Integer> ans = new Vector<>();

        // Get the size of the array
        int n = arr.length;

        // We need to add 1, so initially carry = 1
        int carry = 1;

        // Start from the last digit
        for (int i = n - 1; i >= 0; i--) {

            // If adding carry does not make the digit greater than 9
            if (arr[i] + carry <= 9) {

                // Add the updated digit to the answer
                ans.add(arr[i] + carry);

                // No more carry is needed
                carry = 0;

            } else {

                // 9 + 1 = 10, so put 0
                ans.add(0);

                // Carry 1 to the next digit
                carry = 1;
            }
        }

        // If carry is still 1,
        // we need to add 1 at the beginning
        // Example: 999 + 1 = 1000
        if (carry == 1) {
            ans.add(1);
        }

        // Digits were added from right to left,
        // so reverse the Vector
        Collections.reverse(ans);

        // Return the final answer
        return ans;
    }

    public static void main(String[] args) {

        // Example input: 129
        int[] arr = {1, 2, 9};

        // Call the addOne method
        Vector<Integer> result = addOne(arr);

        // Print the result
        System.out.println(result);
    }
}
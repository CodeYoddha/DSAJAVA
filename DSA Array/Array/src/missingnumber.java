public class missingnumber {

    // Method to find the missing number in the array
    static int missingnum(int arr[]) {

        // The array contains numbers from 1 to n,
        // but one number is missing.
        // Therefore, n is one more than the array length.
        int n = arr.length + 1;

        // Calculate the sum of numbers from 1 to n
        // Formula: n * (n + 1) / 2
        int sum = n * (n + 1) / 2;

        // Variable to store the sum of elements present in the array
        int arraySum = 0;

        // Enhanced for loop to add all array elements
        for (int ele : arr) {
            arraySum += ele;
        }

        // The difference between the expected sum
        // and the actual sum is the missing number
        return sum - arraySum;
    }

    public static void main(String[] args) {

        // Example array: number 3 is missing
        int arr[] = {1, 2, 4, 5};

        // Call the method and print the missing number
        System.out.println(missingnum(arr));
    }
}
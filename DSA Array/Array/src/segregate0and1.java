public class segregate0and1 {

    public static void main(String[] args) {

        // Input array containing only 0s and 1s
        int[] arr = {0, 1, 0, 1, 1, 0};

        // Variables to count the number of 0s and 1s
        int numberof0s = 0;
        int numberof1s = 0;

        // Loop through every element of the array
        for (int ele : arr) {

            // If the element is 0, increase the 0 counter
            if (ele == 0) {
                numberof0s++;
            }

            // Otherwise, the element is 1,
            // so increase the 1 counter
            else {
                numberof1s++;
            }
        }

        // Put all the 0s at the beginning of the array
        // numberof0s tells us how many 0s we need
        for (int i = 0; i < numberof0s; i++) {
            arr[i] = 0;
        }

        // Put all the 1s after the 0s
        // We start from numberof0s because the first part of the array already contains 0s
        for (int i = numberof0s; i < arr.length; i++) {
            arr[i] = 1;
        }

        // Print the final segregated array
        for (int ele : arr) {
            System.out.print(ele + " ");
        }
    }
}
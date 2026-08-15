public class Mergetwosortedarray {

    public static void main(String[] args) {

        // First sorted array
        int[] a = {2, 5, 6, 9, 20};

        // Second sorted array
        int[] b = {1, 3, 4, 5, 7, 8};

        // Create a new array to store elements of both arrays.
        // Its size will be a.length + b.length = 5 + 6 = 11
        int[] c = new int[a.length + b.length];

        // Initially, all elements of c are 0.
        for (int ele : c) {
            System.out.print(ele + " ");
        }
        System.out.println();

        // Call merge method to merge a and b into c
        merge(c, a, b);

        // Print the merged sorted array
        for (int ele : c) {
            System.out.print(ele + " ");
        }
        System.out.println();
    }

    static void merge(int[] c, int[] a, int[] b) {

        // i -> points to the current element of array a
        // j -> points to the current element of array b
        // k -> points to the next empty position in array c
        int i = 0, j = 0, k = 0;

        // Continue comparing elements until we reach
        // the end of either a or b.
        while (i < a.length && j < b.length) {

            // If current element of a is smaller,
            // put a[i] into c[k].
            if (a[i] < b[j]) {
                c[k] = a[i];

                // Move to the next element of a
                i++;

            } else {

                // Otherwise, put b[j] into c[k].
                c[k] = b[j];

                // Move to the next element of b
                j++;
            }

            // Move to the next empty position in c
            k++;
        }

        // At this point, either a or b is completely processed.
        // If some elements are still remaining in a,
        // copy them directly into c.
        while (i < a.length) {
            c[k] = a[i];

            // Move to the next element of a
            i++;

            // Move to the next position of c
            k++;
        }

        // If some elements are still remaining in b,
        // copy them directly into c.
        while (j < b.length) {
            c[k] = b[j];

            // Move to the next element of b
            j++;

            // Move to the next position of c
            k++;
        }
    }
}
import java.util.Scanner; // Imports Scanner class to take input from the user

public class Arraysumsexplanation {
    public static void main(String[] args){

        // Creates a Scanner object to take input from the keyboard
        Scanner sc = new Scanner(System.in);

        // Asks the user to enter the size of the array
        System.out.println("Enter the size of array:");

        // Reads the size entered by the user and stores it in n
        int n = sc.nextInt();

        // Creates an integer array with n elements
        // Array indexes will be from 0 to n-1
        int[] arr=new int[n];

        // Asks the user to enter the elements of the array
        System.out.println("Enter the elements of array:");

        // Loop starts from index 0 and runs while i < n
        // Therefore, i goes from 0 to n-1
        for(int i=0;i<n;i++){

            // Takes an integer input and stores it at index i
            // arr[0] = first element
            // arr[1] = second element
            // ...
            // arr[n-1] = last element
            arr[i]=sc.nextInt();
        }

        // Sum of array

        // Creates a variable to store the sum
        // We start with 0 because we are adding numbers to it
        int sum = 0;

        // Loop goes through every array index from 0 to n-1
        for (int i=0;i<n;i++){

            // Adds the current array element to sum
            // Same as: sum = sum + arr[i]
            sum += arr[i];
        }

        // Prints the total sum of all array elements
        System.out.println(sum);


        // Product of Array

        // Creates a variable to store the product
        // We start with 1 because 1 is the identity value for multiplication
        int product = 1;

        // Loop goes through every array index from 0 to n-1
        for (int i=0;i<n;i++){

            // Multiplies the current array element with product
            // Same as: product = product * arr[i]
            product *= arr[i];
        }

        // Prints the product of all array elements
        System.out.println(product);


        // max of array

        // Assumes the first element (arr[0]) is the maximum
        int max = arr[0];

        // Loop goes through every array index from 0 to n-1
        for (int i=0;i<n;i++){

            // Checks if the current element is greater than max
            if (arr[i]>max){

                // If current element is greater,
                // update max with the current element
                max = arr[i];
            }

            // Prints the current value of max
            // IMPORTANT: This is inside the loop,
            // so max is printed after every iteration
            System.out.println(max);
        }


        // min of array

        // Assumes the first element (arr[0]) is the minimum
        int min = arr[0];

        // Loop goes through every array index from 0 to n-1
        for (int i=0;i<n;i++){

            // Checks if the current element is smaller than min
            if (arr[i]<min){

                // If current element is smaller,
                // update min with the current element
                min = arr[i];
            }

            // Prints the current value of min
            // IMPORTANT: This is inside the loop,
            // so min is printed after every iteration
            System.out.println(min);
        }
    }
}
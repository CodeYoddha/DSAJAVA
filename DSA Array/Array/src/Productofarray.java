public class Productofarray {
    static void main(String[] args) {
        //Product of the array
        int[] arr = {3,1,4,7,5};
        int product = 1;
        for (int i=0;i<arr.length;i++){
            product *=arr[i];
        }
        System.out.println(product);

        //Minimum value of the array
        int min = arr[0];
        for (int i=0;i<arr.length;i++){
            if(arr[i]<min) min = arr[i];
        }
        System.out.println(min);
    }
}
import java.util.Arrays;

public class ShallowcopyDeepcopy {
    static void main(String[] args) {
       int[] arr = {10,1,4,21,74};
       int[] x = arr; //x is a shallow copy of arr
       x[0] = 18;
       int[] y = Arrays.copyOf(arr,arr.length); //deep copy
        y[0]=100;
        System.out.println(y[0]);
        System.out.println(arr[0]);
    }
}
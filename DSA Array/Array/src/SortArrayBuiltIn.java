import java.util.Arrays;

public class SortArrayBuiltIn {
    static void main(String[] args) {
        //sort array in ascending order
        int[] arr = {50,40,30,20,10};
        print(arr);
        Arrays.sort(arr);
        print(arr);
    }

    static void print(int[] arr) {
        for (int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
}
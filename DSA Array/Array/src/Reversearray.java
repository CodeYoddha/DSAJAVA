public class Reversearray {
    static void main(String[] args) {
        int[] arr = {7,2,4,8,1};
        int n = arr.length;
        int i = 0, j = n-1;
        while(i<j){
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }
        for (int ele : arr){
            System.out.println(ele+" ");
        }
    }
}
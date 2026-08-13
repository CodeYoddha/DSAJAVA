import java.util.Scanner;
public class Arraysums {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of array:");
        int n = sc.nextInt();
        int[] arr=new int[n];
        System.out.println("Enter the elements of array:");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        //Sum of array
        int sum = 0;
        for (int i=0;i<n;i++){
            sum += arr[i];
        }
        System.out.println(sum);

        //Product of Array
        long product = 1;
        for (int i=0;i<n;i++){
            product *= arr[i];
        }
        System.out.println(product);

        //max of array
        int max = arr[0];
        for (int i=0;i<n;i++){
            if (arr[i]>max){
                max = arr[i];
            }
            System.out.println(max);
        }
        //min of array
        int min = arr[0];
        for (int i=0;i<n;i++){
            if (arr[i]<min){
                min = arr[i];
            }
            System.out.println(min);
        }
    }
}
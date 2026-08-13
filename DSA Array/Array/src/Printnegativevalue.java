import java.util.Scanner;

public class Printnegativevalue {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the array size:");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter Array elements:");
        for (int i=0;i<n;i++) {
            arr[i] = sc.nextInt();
        }
            //Printing negative values
        System.out.println("Negative values are:");
            for (int i=0;i<n;i++){
                if(arr[i]<0){
                    System.out.println(arr[i]+" ");
                }
            }
    }
}

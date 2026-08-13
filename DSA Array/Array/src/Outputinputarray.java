import java.util.Scanner;

public class Outputinputarray {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
//        int[] arr= {5,4,7,4,2};
//        System.out.println(arr.length);
//        for(int i=0;i<6;i++){
//            System.out.println(arr[i]+" ");
//        }
//        System.out.println(arr[0]);
//        System.out.println(arr[1]);
//        System.out.println(arr[2]);
//        System.out.println(arr[3]);
//        System.out.println(arr[4]);
        int[] arr = new int[7];
//        for(int i=0;i<7;i++){
//            System.out.println(arr[i]+"");
//        }
        for (int i=0;i<7;i++){
            arr[i]=sc.nextInt();
        }
        for (int i=0;i<7;i++){
            int x=sc.nextInt();
            System.out.println(arr[i]+" ");
        }
    }
}

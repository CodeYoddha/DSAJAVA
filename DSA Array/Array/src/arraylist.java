import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

public class arraylist {
    static void main(String[] args) {
        ArrayList<Integer> arr = new ArrayList<>();
        arr.add(25);
        arr.add(23);
        arr.add(14);
        arr.add(10);
        System.out.println(arr.get(3));
        arr.set(3,47); //arr.set(Index number, New number which we want to set)
        System.out.println(arr);
        int n = arr.size();
        for(int i=0;i<n;i++){
            System.out.println(arr.get(1)+" ");
        }
        for (int ele : arr){
            System.out.println(ele+" ");
        }
        //Array: 25, 23, 14, 47
        arr.add(78); //New array: 25, 23, 14, 47, 78
        arr.add(1,84);
        System.out.println(arr);
        arr.remove(5);
        System.out.println(arr);
        Collections.reverse(arr);
        System.out.println(arr);
        int i=0, j = arr.size()-1; //reverse printing of array
        while(i<j){
            int temp= arr.get(i);
            arr.set(i,arr.get(j));
            arr.set(j,temp);
            i++;
            j--;
        }
        ArrayList<Character> arr2 = new ArrayList<>();
    }
}
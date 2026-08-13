//public class Linearsearch {
//    static void main(String[] args) {
//       int[] arr = {14,2,1,7,54};
//       int target = 14;
//       boolean found = false; //False means the element is not available in array
//       for (int i=0;i<arr.length;i++){
//           if (arr[i]==target){
//               found = true; // True means the target is in the array
//               break;
//           }
//       } // found is been replaced with flag
//       if(found==true){
//           System.out.println("Target exists");
//       }else{
//           System.out.println("Target does not exist");
//       }
//    }
//}

//Linear search with index
public class Linearsearch {
    static void main(String[] args) {
        int[] arr = {14,2,1,7,54};
        int target = 14;
        int found = -1; //False means the element is not available in array
        for (int i=0;i<arr.length;i++){
            if (arr[i]==target){
                found = i; //any number excepts -1 means target array is found
                break;
            }
        } // found is been replaced with flag
        if(found!=-1){
            System.out.println("Target exists in array at index "+found);
        }else{
            System.out.println("Target does not exist");
        }
    }
}
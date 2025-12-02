// public class MinimumNumber{

//     public static int findMinimum(int[]arr){
        
//         int min =arr[0];
//         for(int i =0;i<arr.length;i++){
//             if (arr [i]<min){
//                  min=arr[i];

//             }
//         }
//          return min;

//     }
//     public static void main(String[]args){
//         int arr[]={5,6,9,10,25,-9};
//         System.out.println(findMinimum(arr));

//     }

// }  
public class MaxMinArray {
    public static void main(String[] args) {
        int[] arr = {3, 5, 7, 2, 8};
        int max = arr[0];
        int min = arr[0];

        for (int num : arr) {
            if (num > max) max = num;
            if (num < min) min = num;
        }

        System.out.println("Max: " + max);
        System.out.println("Min: " + min);
    }
}

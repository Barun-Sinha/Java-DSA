package binarySearchAlgorithm;

public class binarySearch {

    static int binarySearchCode(int[] arr, int target){
        int start = 0;
        int end = arr.length - 1;
        int mid = start + ((end-start)/2);
        while(start<=end){
            if(arr[mid] == target){
                return mid;
            }else if(arr[mid]>target){
                end = mid-1;
            }else if(arr[mid]<target){
                start = mid+1;
            }
            mid = start + ((end-start)/2);
        }
        return -1;
    }

    public  static void main(String[] args){
        int [] arr = {-1,0,3,5,9,12};
        System.out.println(binarySearchCode(arr,9));
    }

}

package binarySearchAlgorithm;

public class lowerBound {

    static int lowerBoundCode(int[] arr, int target){
        int s = 0;
        int e = arr.length - 1;
        int ans = 0;
        while(s<=e){
            int mid = s + ((e-s)/2);
            if(arr[mid] >= target){
                ans = mid;
                e = mid-1;
            }
            else {
                s = mid+1;
            }
        }
        return ans;
    }

    public static void main(String[] args){
        int[] arr = {10,20,30,30,30,30,50,50};
        System.out.println(lowerBoundCode(arr,35));
    }
}

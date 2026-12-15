package binarySearchAlgorithm;

public class lowerBound {

    static int lowerBoundCode(int[] arr, int target){

        //Condition	            Lower Bound	            Upper Bound
        //Comparison	        arr[mid] >= target	    arr[mid] > target
        //Condition true	    high = mid - 1	        high = mid - 1
        //Condition false	    low = mid + 1	        low = mid + 1

        int s = 0;
        int e = arr.length - 1;
        int ans = -1;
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

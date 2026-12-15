package binarySearchAlgorithm;

public class upperBound {

    static int upperBoundCode(int[] arr, int target){

        //Condition	            Lower Bound	            Upper Bound
        //Comparison	        arr[mid] >= target	    arr[mid] > target
        //Condition true	    high = mid - 1	        high = mid - 1
        //Condition false	    low = mid + 1	        low = mid + 1

        int ans = -1;
        int s = 0;
        int e = arr.length - 1;
        while(s<=e){
            int mid = s + ((e-s)/2);
            if(arr[mid] <= target){
                s = mid+1;
            }else{
                ans = mid;
                e= mid-1;
            }
        }
        return ans;
    }

    public static void main(String[] args){
        int[] arr = {10,20,30,40,50,60,70};
        System.out.println(upperBoundCode(arr,53));
    }
}

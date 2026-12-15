package binarySearchAlgorithm;

public class findNumberOfOccurrence {

    //when we are working with the occurrence problem,
    // we need to initialize (ans) with n in both lower and upper bound metho
    static int upperBoundCode(int[] arr, int target){

        //Condition	            Lower Bound	            Upper Bound
        //Comparison	        arr[mid] >= target	    arr[mid] > target
        //Condition true	    high = mid - 1	        high = mid - 1
        //Condition false	    low = mid + 1	        low = mid + 1

        int n = arr.length;
        int ans = n;
        int s = 0;
        int e = n - 1;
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

    static int lowerBoundCode(int[] arr, int target){

        //Condition	            Lower Bound	            Upper Bound
        //Comparison	        arr[mid] >= target	    arr[mid] > target
        //Condition true	    high = mid - 1	        high = mid - 1
        //Condition false	    low = mid + 1	        low = mid + 1

        int n = arr.length;
        int s = 0;
        int e = n-1;
        int ans = n;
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

    static int NumberOfOccurrenceCode(int[] arr, int target){
        return upperBoundCode(arr,target) - lowerBoundCode(arr,target);
    }

    public static void main(String[] args){
//        int[] arr = {10,20,30,40,40,40,40,40,40,50,50,60};
        int[] arr = {12,12,12,13,14,15};
        System.out.println(NumberOfOccurrenceCode(arr,12));
    }

}

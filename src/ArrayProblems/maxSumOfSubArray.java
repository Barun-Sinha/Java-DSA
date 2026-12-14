package ArrayProblems;

public class maxSumOfSubArray {

    static int maxSumOfArrayCode(int[] arr){
//  Kadane's Algorithm
//  logic remains same as of max sum
//  only key point is for each iteration we need to check if the sum is negative we need to make sum=0
        int sum=0;
        int maxSum = Integer.MIN_VALUE;
        for(int i =0;i<arr.length;i++){
            sum=sum+arr[i];
            if(sum>maxSum){
                maxSum = sum;
            }
            if(sum<0){
                sum=0;
            }
        }
        return maxSum;
    }

    public static void main(String[] args){
        int[] arr = {1};
        System.out.println(maxSumOfArrayCode(arr));
    }

}

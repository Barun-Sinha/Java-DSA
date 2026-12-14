package ArrayProblems;

public class findPivotIndex {

    //Pivot element are the element whose sum of all left element is equal to the sum of all right element.

    static int findPivotIndexCode(int[] arr){
        //Here we are creating two array for storing the left sum and right sum.
        //Then I compare both array and where we see the same element we return the index otherwise -1
        int n = arr.length;
        int leftSum[] = new int[n];
        int rightSum[] = new int[n];

        leftSum[0] = arr[0];
        for(int i=1;i<n;i++){
            leftSum[i] = leftSum[i-1]+arr[i];
        }
        rightSum[n-1]= arr[n-1];
        for(int i=n-2;i>=0;i--){
            rightSum[i] = rightSum[i+1] + arr[i];
        }

        for(int i=0;i<n;i++){
            if(leftSum[i]==rightSum[i]){
                return i;
            }
        }
        return -1;
    }
    public static void main(String[] args){
        int[] arr = {1,7,3,6,5,6};
        System.out.println(findPivotIndexCode(arr));
    }
}

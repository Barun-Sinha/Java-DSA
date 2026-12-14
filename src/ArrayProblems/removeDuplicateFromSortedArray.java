package ArrayProblems;

public class removeDuplicateFromSortedArray {

    static int removeDuplicateFromSortedArrayCode(int[] arr){
        //Here we need to return the length of the new array after removing the duplicates.
        //we need to solve this in O(1) space.
        int n=arr.length;
        int i=0;
        int j=1;
        while(j<n){
            if(arr[j]!=arr[i]){
                i++;
                arr[i]=arr[j];
            }
            j++;
        }
        return i+1;
    }

    public static void main(String[] args){
        int[] arr={0,0,1,1,1,2,2,3,3,4,4,5,5,5,5,5};
        System.out.println(removeDuplicateFromSortedArrayCode(arr));
    }
}


package ArrayProblems;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class missingElementfromArrayOfDuplicate {
    static int[] missingElementfromArrayOfDuplicateCode(int[] arr){
//  Approach: Index Marking
//  Treat each element as an index (element - 1).
//  Means in ideal case when we had the sorted array and all the element present from 1 to n, then the position of each element would be index-1
//  Mark the corresponding index as negative to indicate that the number is present.
//  Use Math.abs() because an element might already be negative.
//  Finally, all indices having positive values represent missing numbers.
//  Return (index + 1) for those indices.
        List<Integer> result = new ArrayList<>();
        int n=arr.length;
        for(int ele: arr){
            int value= Math.abs(ele);
            if(arr[value-1] > 0){
                arr[value-1] = -arr[value-1];
            }
        }
        for(int i=0;i<n;i++){
            if(arr[i]>0){
                result.add(i+1);
            }
        }
        return result.stream().mapToInt(Integer::intValue).toArray();
    }

    public static void main(String[] args){
        int[] arr = {1,4,4,5,2,3};
        System.out.println(Arrays.toString(missingElementfromArrayOfDuplicateCode(arr)));
    }
}

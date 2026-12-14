package ArrayProblems;

import java.util.HashMap;

public class findFristRepeatingElement {

    static int findFirstRepeatingElementCode(int[] arr){
        HashMap<Integer,Integer> freq = new HashMap<>();
        for(int ele : arr){
            freq.put(ele,freq.getOrDefault(ele,0)+1);
        }
        for(int ele:arr){
            if(freq.get(ele)>1){
                return ele;
            }
        }
        return -1;
    }

    public static void main(String[] args){
        int arr[] = {10,5,3,4,9,8,6,11};
        System.out.println(findFirstRepeatingElementCode(arr));
    }
}

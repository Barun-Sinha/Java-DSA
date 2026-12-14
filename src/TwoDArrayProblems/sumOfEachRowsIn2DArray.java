package TwoDArrayProblems;

import java.util.ArrayList;
import java.util.List;

public class sumOfEachRowsIn2DArray {

    static List<Integer> sumOfEachRowsIn2DArrayCode(int[][] arr){
        int m = arr.length;
        int n = arr[0].length;

        List<Integer> result = new ArrayList<>();

        for(int row=0;row<m;row++){
            int sum=0;
            for(int col=0;col<n;col++){
                int value = arr[row][col];
                sum=sum+value;
            }
            result.add(sum);
        }
        return result;
    }

    public static void main(String[] args){
        int[][] arr = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        List<Integer> ans = sumOfEachRowsIn2DArrayCode(arr);
        for(int ele:ans){
            System.out.println(ele);
        }
    }

}

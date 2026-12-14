package TwoDArrayProblems;

import java.util.ArrayList;
import java.util.List;

public class wavePrintAMatrix {
    static List<Integer> wavePrintAMatrixCode(int[][] arr){
        List<Integer> result = new ArrayList<>();
        int m = arr.length;
        int n = arr[0].length;
        for(int col=0;col<n;col++){
            if((col & 1)==1){
                for(int row=m-1;row>=0;row--){
                    result.add(arr[row][col]);
                }
            }else {
                for(int row=0;row<m;row++){
                    result.add(arr[row][col]);
                }
            }
        }
        return result;
    }

    public static void main(String[] args){
        int[][] arr = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        List<Integer> ans = wavePrintAMatrixCode(arr);
        for (int ele : ans){
            System.out.println(ele);
        }
    }
}

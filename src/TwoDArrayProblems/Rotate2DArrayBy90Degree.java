package TwoDArrayProblems;

public class Rotate2DArrayBy90Degree {

    static int[][] transpose(int[][] arr){
        //Here we are doing the in-place transpose and not taking any new array for result,
        //For this to work we will iterate from 0 to <m in outer loop and from i+1 to <n in inner loop.
        int m=arr.length;
        int n=arr[0].length;
        for(int i=0;i<m;i++){
            for(int j=i+1;j<n;j++){
                int temp = arr[i][j];
                arr[i][j] = arr[j][i];
                arr[j][i] = temp;
            }
        }
        return arr;
    }

    static int[][] Rotate2DArrayBy90DegreeCode(int[][] arr){
        transpose(arr);
        int m = arr.length;
        int n = arr[0].length;
        for(int i=0;i<m;i++){
            int startCol = 0;
            int lastCol = n-1;
            while(startCol < lastCol){
                int temp = arr[i][startCol];
                arr[i][startCol] = arr[i][lastCol];
                arr[i][lastCol] = temp;
                startCol++;
                lastCol--;
            }
        }
        return arr;
    }

    public static void main(String[] args){
        int[][] arr = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[0].length;j++){
                System.out.print(arr[i][j] + " ");
            }
            System.out.println(" ");
        }
        int[][] ans = Rotate2DArrayBy90DegreeCode(arr);
        for(int i=0;i<ans.length;i++){
            for(int j=0;j<ans[0].length;j++){
                System.out.print(ans[i][j] + " ");
            }
            System.out.println(" ");
        }
    }
}

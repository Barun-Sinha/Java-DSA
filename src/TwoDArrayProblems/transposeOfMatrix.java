package TwoDArrayProblems;

public class transposeOfMatrix {

//In this method we are creating one new 2D array to get the result.
//But We can are asked to solve this in in-place
//Means we need to return the same array and not allowed to create new 2D array
//Then refer Rotate2DArrayBy90Degree solution in which in-place transpose is done.

    static int[][] transposeOfMatrixCode(int[][] arr){
        int totalRows = arr.length;
        int totalColums = arr[0].length;

        int newTotalRows = totalColums;
        int newTotalColumns = totalRows;
        int[][] result = new int[newTotalRows][newTotalColumns];

        for(int i=0;i<totalRows;i++){
            for (int j=0;j<totalColums;j++){
                result[j][i] = arr[i][j];
            }
        }

        return result;
    }

    public static void main(String[] args){
        int[][] arr = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        int[][] ans = transposeOfMatrixCode(arr);
        for(int i=0;i<ans.length;i++){
            for(int j=0;j<ans[0].length;j++){
                System.out.print(ans[i][j] + " ");
            }
            System.out.println(" ");
        }
    }

}

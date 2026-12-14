package TwoDArrayProblems;

public class spiralPrintMatrix {

    static void spiralPrintMatrixCode(int[][] arr){
        int m=arr.length;
        int n=arr[0].length;
        int startingRow = 0;
        int startingColumn = 0;
        int endingRow = m-1;
        int endingColumn = n-1;
        while(startingRow<=endingRow && startingColumn<=endingColumn){
            //row wise left to right -> startingRow print krni h , from startingCol to endingCol
            for(int col = startingColumn;col<=endingColumn;col++){
                System.out.println(arr[startingRow][col]);
            }
            startingRow++;
            //column wise top to bottom -> endingColumn print krni h, from startingRow to endingRow
            for(int row=startingRow;row<=endingRow;row++){
                System.out.println(arr[row][endingColumn]);
            }
            endingColumn--;
            //row wise right to left -> endingRow print krni h , from endingCol to startingCol
            if(startingRow<=endingRow){
                for(int col=endingColumn;col>=startingColumn;col--){
                    System.out.println(arr[endingRow][col]);
                }
                endingRow--;
            }
            //column wise bottom to top -> startingColumn print krni h, from endingRow to startingRow
            if(startingColumn <= endingColumn){
                for(int row=endingRow;row>=startingRow;row--){
                    System.out.println(arr[row][startingColumn]);
                }
                startingColumn++;
            }
        }
    }

    public static void main(String[] args){
        int[][] arr = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        spiralPrintMatrixCode(arr);
    }

}

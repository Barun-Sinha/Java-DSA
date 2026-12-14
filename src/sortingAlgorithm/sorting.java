package sortingAlgorithm;

public class sorting {

    static void bubbleSort(int[] arr){ // T.C -> O(n^2)
        int n = arr.length;
        for(int i=0;i<n-1;i++){
            for(int j=0;j<n-1-i;j++){
                //in each iteration the max element will be sent to the last place using swap of adjacent element
                if(arr[j]>arr[j+1]){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }
    }

    static void selectionSort(int[] arr){  // T.C -> O(n^2)
        //outer loop for round
        int n = arr.length;
        for(int i=0;i<n;i++){
            int minIndex = i;
            //inner loop -> comparison arr[j] and arr[minIndex]
            for(int j=i+1;j<n;j++)
            {
                if(arr[j]<arr[minIndex]){
                    minIndex = j;
                }
            }
            //when the comparison is completed
            //swap arr[i],arr[minIndex]
            int temp= arr[i];
            arr[i] = arr[minIndex];
            arr[minIndex] = temp;
        }
    }

    static void insertionSort(int[] arr){
        int n = arr.length;
        for(int i=1;i<n;i++){
            int prev = i-1;
            int currValue = arr[i];
            //shifting
            while(prev >= 0 && currValue < arr[prev]){
                arr[prev+1] = arr[prev];
                prev--;
            }
            //we have a empty space now
            //place the current value
            arr[prev+1] = currValue;
        }
    }

    public static void main(String[] args){
        int arr[] = {2,5,1,6,4,3};
        insertionSort(arr);
        System.out.println("Printing the array : ");
        for(int ele : arr){
            System.out.print(ele + " ");
        }
    }

}

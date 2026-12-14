package ArrayProblems;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

public class ArrayBasicProblems {

    static double getAverage(int[] arr){
        double sum=0;
        for(int ele : arr){
            sum=ele+sum;
        }
        return sum /arr.length;
    }

    static int[] getMultipleBy10(int[] arr){
        int n = arr.length;
        int result[] = new int[n];
        for(int i=0;i<n;i++){
            result[i] = arr[i] * 10;
        }
        return result;
    }
    static boolean searchElement(int arr[], int key){
        for(int ele : arr){
            if(ele == key){
                return true;
            }
        }
        return false;
    }

    static int findMaxElement(int arr[]){
        int result = arr[0];
        for(int i =1;i<arr.length;i++){
//            if(arr[i]>result){
//                result=arr[i];
//            }
            result=Math.max(result,arr[i]);
        }
        return result;
    }

    static int[] findPosNegSum(int arr[]){
        int posNum = 0;
        int negNum = 0;
        for(int ele : arr){
            if(ele>0){
                posNum+=ele;
            } else if (ele<0){
                negNum += ele;
            }
        }
        int result[] ={posNum,negNum};
        return result;
    }

    static int[] countOfZerosAndOne(int[] arr){
        int countOne=0;
        int countZero=0;
        for(int ele: arr){
            if(ele==1){
                countOne++;
            }else if(ele==0){
                countZero++;
            }
        }
        return new int[]{countOne,countZero};
    }

    static int getUnsortedElement(int[] arr){
        for(int i= 0;i<arr.length-1;i++){
            if(arr == null || arr.length < 2){
                return -1;
            }
            if(arr[i+1]<arr[i]){
                return arr[i+1];
            }
        }
        return -1;
    }

    static int[] swapAlternateElement(int[] arr){
        for(int i =0;i<arr.length-1;i+=2){
            int temp=arr[i];
            arr[i]=arr[i+1];
            arr[i+1]=temp;
        }
        return arr;
    }

    static int[] printIntersection(int[] arr1, int[] arr2){
        ArrayList<Integer> result = new ArrayList<>();
        for(int i =0;i<arr1.length;i++){
            for(int ele : arr2){
                if(ele==arr1[i]){
                    result.add(ele);
                    break;
                }
            }
        }
        return result.stream().mapToInt(Integer::intValue).toArray();
    }

    static void printAlternateExtreme(int[] arr){
        int n= arr.length;
        int i = 0;
        int j=n-1;
        while(i<=j){
            if(i==j){
                System.out.println(arr[i]);
                return;
            }
            else{
                System.out.println(arr[i]);
                i++;
                System.out.println(arr[j]);
                j--;
            }
        }
    }

    static int[] reverseArray(int[] arr){
        int n=arr.length;
        int i=0;
        int j=n-1;
        while(i<j){
            int temp=arr[i];
            arr[i]=arr[j];
            arr[j]=temp;
            i++;
            j--;
        }
        return arr;
    }

    static int[] shiftElementBy1(int[] arr){
        int n = arr.length;
        int temp= arr[n-1];
        for(int i=n-1;i>0;i--){
            arr[i]=arr[i-1];
        }
        arr[0]=temp;
        return arr;
    }

    static int[] shiftbyAnykey(int[] arr, int k){
        int n= arr.length;
        k=k%n;
        for(int i=0;i<k;i++){
            int temp=arr[n-1];
            for(int j=n-1;j>0;j--){
                arr[j]=arr[j-1];
            }
            arr[0]=temp;
        }
        return arr;
    }

    static int[] getHighestAndLowestFreqElement(int[] arr){
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int ele : arr){
            map.put(ele,map.getOrDefault(ele,0)+1);
        };
        int maxFreq = -1;
        int maxFreqKey = -1;
        int minFreq=50;
        int minFreqKey=50;
        for(int key : map.keySet()){
            int value=map.get(key);
            if(value>maxFreq){
                maxFreqKey=key;
                maxFreq=map.get(key);
            }
            if(value<minFreq){
                minFreqKey=key;
                minFreq=value;
            }
        }
        return new int[]{minFreqKey,maxFreqKey};
    }

    static int[] getUnion(int[] arr1, int[] arr2){
        HashSet<Integer> set = new HashSet<>();
        for(int num:arr1){
            set.add(num);
        }
        for(int num:arr2){
            set.add(num);
        }
        return set.stream().mapToInt(Integer::intValue).toArray();
    }

    static int[] shiftAllZeroLeft_AllOneRight(int[] arr){
        int n=arr.length;
        int i=0;
        int j=n-1;
        while(i<j) {
            if (arr[i] == 1 && arr[j] == 0) {
                arr[i]=0;
                arr[j]=1;
            }
            if (arr[i] == 0) {
                i++;
            }
            if (arr[j] == 1) {
                j--;
            }
        }
        return arr;
    }

    static int uniqueElement(int[] arr){
        int xorSum=0;
        for(int num:arr){
            xorSum = xorSum^num;
        }
        return xorSum;
    }

    static int missingElement(int[] arr){
        int xorSum=0;
        for(int num:arr){
            xorSum=xorSum^num;
        }
        for(int i=0;i<=arr.length;i++){
            xorSum=xorSum^i;
        }
        return xorSum;
    }

    public static void main(String[] args){
//        int[] arr = {1,2,3,4,5,6,7,8,9,10};
//        System.out.println(getAverage(arr));
//        System.out.println(Arrays.toString(getMultipleBy10(arr)));
//        System.out.println(searchElement(arr,13));
//        System.out.println(findMaxElement(arr));
//        int newArray[]={1,-2,3,-4,5,-6,7};
//        int newArray[] = {0,1,0,1,0,1,0,1,0,1,0,1,1,1,0,0,0,1,1,0,1,0,1,0,1};
//        System.out.println(Arrays.toString(countOfZerosAndOne(newArray)));
//        int[] arr = {2,4,6,8,9,10,12,14};
//        System.out.println(Arrays.toString(swapAlternateElement(arr)));
//        int[] arr1 = {1, 2, 3, 4, 5,6};
//        int[] arr2 = {3, 4, 5, 6, 7};
//
//        System.out.println(Arrays.toString(printIntersection(arr1, arr2)));
//        System.out.println(Arrays.toString(shiftElementBy1(arr1)));
//        System.out.println(Arrays.toString(shiftbyAnykey(arr1,9)));
//        printAlternateExtreme(arr1);
//        int[] arr3 = {1,2,2,3,3,3,4,4,4,4,4,4,4,5,5,5,5,5};
//        System.out.println(getMode(arr3));
//        System.out.println(Arrays.toString(getHighestAndLowestFreqElement(arr3)));
//        System.out.println(Arrays.toString(getUnion(arr1,arr2)));
//        int[] arr4 = {1,0,1,0,1,0,1,0,1,0,0,0,1,1,0,1,0,1,1,1,0,1,0};
//        System.out.println(Arrays.toString(shiftAllZeroLeft_AllOneRight(arr4)));
//        int[] arr = {5,2,3,4,3,4,5};
//        System.out.println(uniqueElement(arr));
//        int arr[] = {0,1,2,3,4,6,7,8,9};
//        System.out.println(missingElement(arr));
    }
}

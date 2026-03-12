package array.searching;

import java.util.Arrays;

public class BinarySearch {
    public static void main(String[] args) {
        int[] arr = {2, 546, 23, 78, 7, 798, 786, 3, 2332, 356};
        int target = 2332;
        int result = binarySearch(arr, target);
        System.out.println("Index is : "+result);
    }

    private static int binarySearch(int[] arr, int target) {
        Arrays.sort(arr);
        System.out.println(Arrays.toString(arr));
        int low = 0;
        int high = arr.length-1;
        while(low<=high)
        {
            int mid = low + (high-low)/2;

            System.out.println("Mid is  :"+mid);
            if(arr[mid] == target)
            {
                return mid;
            }
            if(arr[mid] > target)
            {
                high = mid-1;
            }
            if(arr[mid] < target)
            {
                low = mid+1;
            }
        }
        return -1;
    }
}

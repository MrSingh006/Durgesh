package array.arrayQuestions;

import java.util.Arrays;

public class ReverseArray_2 {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        System.out.println(Arrays.toString(reverseArray(arr)));
        System.out.println(Arrays.toString(reverseArrayTwoPointer(arr)));
    }
    public static int[] reverseArrayTwoPointer(int[] arr)
    {
        int n = arr.length;
        for(int i =0; i<n/2;i++)
        {
            int temp = arr[i];
            arr[i] = arr[n-1-i];
            arr[n-1-i] = temp;
        }
        return arr;
    }
    public static int[] reverseArray(int[] arr)
    {
        int[] reverse = new int[arr.length];
        for(int i=0; i<arr.length;i++)
        {
            reverse[i] = arr[arr.length-1-i];
        }
        return reverse;
    }
}



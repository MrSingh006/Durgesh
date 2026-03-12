package array.questions50;

import java.util.Arrays;

public class ReverseArrayImportant {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        reverseArrayBrute(arr);
        reverseArrayTwoPointer(arr);
    }

    private static void reverseArrayTwoPointer(int[] arr) {
        int left = 0;
        int right = arr.length -1;
        while(left<right)
        {
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }
        System.out.println("Two Pointer : "+Arrays.toString(arr));
    }

    private static void reverseArrayBrute(int[] arr) {
        int[] arr1 = new int[arr.length];
        for(int i =0; i<arr.length;i++)
        {
            arr1[arr.length-1-i] = arr[i];
        }
        System.out.println(Arrays.toString(arr1));
    }
}

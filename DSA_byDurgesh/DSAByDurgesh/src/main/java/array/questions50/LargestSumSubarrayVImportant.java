package array.questions50;

import java.util.Arrays;

public class LargestSumSubarrayVImportant {
    public static void main(String[] args) {
        int[] arr = {-2, -3, 4, -1, -2, 1, 5, -3};
        largestSumSubarray(arr);
    }

    // Kadane's Algorithm and print max subarray also
    private static void largestSumSubarray(int[] arr) {
        int max = Integer.MIN_VALUE;
        int maxSoFar =0;

        int startIndex = 0;
        int tempStart = 0;
        int lastIndex = 0;
        for(int i=0; i<arr.length;i++)
        {
            // -ve or +ve it is adding to maxSoFar
            maxSoFar+=arr[i];
            if(maxSoFar>max)
            {
                max = maxSoFar;
                startIndex = tempStart;
                lastIndex = i;
            }
            // we are doing this to reset the pointer to zero if maxSoFar is less than 0.
            if(maxSoFar<0)
            {
                maxSoFar =0;
                tempStart = i + 1; // next element might be the start of a new subarray
            }
        }
        System.out.println("Max sum is : "+max);
        for(int i = startIndex; i<=lastIndex;i++)
        {
            System.out.print(arr[i]+", ");
        }
    }
}

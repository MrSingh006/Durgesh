package array.questions50;

import java.util.Arrays;

public class RotateToRight {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        int k = 2;
        System.out.println(Arrays.toString(rotateRight(arr, k)));
    }

    private static int[] rotateRight(int[] nums, int k) {
        int n = nums.length;
        // writing this in case value of "K" is greater than nums.length
        k = k%n;
        int[] rotated = new int[n];

        for(int i =0;i<n;i++)
        {
            rotated[(k+i)%n] = nums[i];
        }
        for(int i = 0; i<nums.length;i++)
        {
            nums[i] = rotated[i];
        }
        return nums;
    }
}

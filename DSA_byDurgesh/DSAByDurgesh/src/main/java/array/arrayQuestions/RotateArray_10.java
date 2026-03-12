package array.arrayQuestions;

import java.util.Arrays;

public class RotateArray_10 {
    public static void main(String[] args) {
        int[] nums = {1,2,3,4,5,6,7};
        int k = 10;
        rotateArray(nums,k);
    }

    private static void rotateArray(int[] nums, int k) {
        int j = k%nums.length-1;
        int[] rotate = new int[nums.length];
        for(int i =0; i<nums.length; i++)
        {
            if(k%nums.length<nums.length)
            {
                rotate[k%nums.length] = nums[i];
                k++;
            }
            if(j>=0)
            {
                rotate[j]= nums[nums.length-1-i];
                j--;
            }
        }
        for(int i =0; i<nums.length; i++)
        {
            nums[i] = rotate[i];
        }
        System.out.println(Arrays.toString(nums));
    }
}

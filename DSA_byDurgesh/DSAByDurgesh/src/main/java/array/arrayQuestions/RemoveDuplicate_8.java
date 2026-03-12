package array.arrayQuestions;

import java.util.Arrays;

public class RemoveDuplicate_8 {
    public static void main(String[] args) {

//            int[] arr = {1, 1, 2, 2, 3, 4, 4};
//            int j = 0;
//            for (int i = 0; i < arr.length - 1; i++)
//            {
//                if (arr[i] != arr[i + 1])
//                {
//                    arr[j] = arr[i];
//                    j++;
//                }
//            }
//            arr[j++] = arr[arr.length - 1];
//            for (int i = 0; i < j; i++) {
//                System.out.print(arr[i] + " ");
//            }

        int[] arr = {1, 1, 2, 2, 3, 4, 4};
        removeDuplicateFromSortedArray(arr);
    }

    private static void removeDuplicateFromSortedArray(int[] arr) {
        int index = 0;
        for(int i=0;i<arr.length-1;i++)
        {
            if(arr[i] != arr[i+1])
            {
                arr[index] = arr[i];
                index++;
            }
        }
        arr[index++] = arr[arr.length - 1];
        System.out.println(Arrays.toString(arr));
    }

}

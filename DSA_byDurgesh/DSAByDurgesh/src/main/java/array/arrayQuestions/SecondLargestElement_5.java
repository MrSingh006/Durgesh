package array.arrayQuestions;

import java.util.Arrays;

public class SecondLargestElement_5 {
    public static void main(String[] args) {
        int[] arr = {3, 5, 7, 2, 8};
        secondLargestElement(arr);
        secondLargestElementBySorting(arr);
    }

    private static void secondLargestElement(int[] arr) {
        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;
        for(int num : arr)
        {
            if(num>largest)
            {
                secondLargest = largest;
                largest = num;
            }
            else if(num>secondLargest && num<largest)
            {
                secondLargest = num;
            }
        }
        System.out.println("secondLargest is :" +secondLargest);
    }

    //    Note : "Arrays.sort()" sorts the original array
    public static void secondLargestElementBySorting(int[] arr)
    {
        Arrays.sort(arr);
        System.out.println(Arrays.toString(arr));
        System.out.println(arr[arr.length-2]);
    }
}

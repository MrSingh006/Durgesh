package array.questions50;

public class MaxElementInArray {
    public static void main(String[] args) {
        int[] arr = {1, 2, 100, 4, 5};
        maxElement(arr);
    }

    private static void maxElement(int[] arr) {
        int max = Integer.MIN_VALUE;
        for(int i =0;i<arr.length;i++)
        {
            if(arr[i]>max)
            {
                max = arr[i];
            }
        }
        System.out.println(max);
    }
}

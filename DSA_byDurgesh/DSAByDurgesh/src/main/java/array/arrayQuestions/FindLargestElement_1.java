package array.arrayQuestions;

public class FindLargestElement_1 {

    public static void main(String[] args) {
        int[] arr = {1,2,9,4,5};
        System.out.println(largestElement(arr));
    }
    public static int largestElement(int[] arr)
    {
        int max= 0;
        for(int i= 0; i<arr.length;i++)
        {
            if(arr[i]>max)
            {
                max = arr[i];
            }
        }
        return max;
    }

}

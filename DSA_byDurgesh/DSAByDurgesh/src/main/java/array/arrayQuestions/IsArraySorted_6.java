package array.arrayQuestions;

public class IsArraySorted_6 {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3,6, 4, 5};
        isArraySorted(arr);
    }
    public static void isArraySorted(int[] arr)
    {
        boolean isSorted = true;
        for(int i =0; i<arr.length-1;i++)
        {
            if(arr[i]>arr[i+1])
            {
                isSorted = false;
                break;
            }
        }
        System.out.println(isSorted);
    }
}
